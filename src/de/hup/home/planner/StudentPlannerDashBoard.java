package de.hup.home.planner;

import de.hup.home.data.util.Lesson;
import de.hup.home.data.model.UserManager;
import de.hup.home.data.persistence.LessonPersistence;
import de.hup.home.data.util.Teacher;
import de.hup.home.enums.Subject;
import de.hup.home.id.*;
import de.hup.home.assignment.*;
import de.hup.home.ui.LoginFrame;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import static de.hup.home.planner.ui.Constants.*;

public class StudentPlannerDashBoard {

    private JPanel weekPlanContainer;
    private final LessonPersistence saveLessonData = new LessonPersistence();
    private final LinkedHashMap<MenuIDs, JFrame> menuFrames = new LinkedHashMap<>();
    private List<Lesson> userLessons = new ArrayList<>();

    private final ArrayList<LessonBlock> lessonBlocks = new ArrayList<>();
    private JFrame mainDashboard;

    public StudentPlannerDashBoard() {
//        System.out.println("StudentPlannerDashBoard Constructor was called!");

        var user = UserManager.getInstance().getCurrentUser();
        user.ifPresent(value -> userLessons = saveLessonData.loadLessonsForUser(value));
        if (user.isEmpty()) {
            throw new RuntimeException("NO USER");
        }
        initializeMainDashboard();
        createMenuFrames();

    }

    //Main Dashboard initialization
    private void initializeMainDashboard() {
//        System.out.println("StudentPlannerDashBoard initializeMainDashboard was called!");
        mainDashboard = createBaseFrame();
        weekPlanContainer = createWeekPlanContainer();

        //Menu Button 'Controller'
        JPanel buttonPanel = createButtonPanel();
        addMenuButtons(buttonPanel);

        createWeekDayPlanner(); //FIXME: Hier beginnt irgendwie der Fehler

        mainDashboard.add(weekPlanContainer);
        mainDashboard.add(buttonPanel);
        mainDashboard.add(createLogoutButton());
        mainDashboard.setLocationRelativeTo(null);
        mainDashboard.setVisible(true);
//        System.out.println("StudentPlannerDashBoard initializeMainDashboard has ended!");
    }

    //Main Background
    private JFrame createBaseFrame() {
        JFrame mainFrame = new JFrame("Main Dashboard");
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        mainFrame.setResizable(false);
        mainFrame.setLayout(null);
        return mainFrame;
    }

    private JPanel createWeekPlanContainer() {
        JPanel weekContainer = new JPanel();
        weekContainer.setLayout(new GridLayout(1, WEEKDAYS_AMOUNT, 5, 0));
        weekContainer.setBounds(WEEK_CONTAINER_X, WEEK_CONTAINER_Y, WEEK_CONTAINER_WIDTH, WEEK_CONTAINER_HEIGHT);
        weekContainer.setBackground(new Color(0, 0, 0, 0));
        return weekContainer;
    }

    //Container for the Menu Buttons
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        panel.setBounds(MENU_BUTTON_PANEL_X, MENU_BUTTON_PANEL_Y, BUTTON_PANEL_WIDTH, BUTTON_PANEL_HEIGHT);

        panel.setBackground(new Color(0, 0, 0, 0));
        panel.add(Box.createHorizontalGlue());
        return panel;
    }

    private void addMenuButtons(JPanel buttonPanel) {
        for (MenuIDs id : MenuIDs.values()) {
            buttonPanel.add(createMenuButton(id));
            buttonPanel.add(Box.createHorizontalGlue());
        }
    }

    private JButton createMenuButton(MenuIDs id) {
        IDButton button = new IDButton(id, id.getDisplayName());
        button.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        button.setMaximumSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        button.addActionListener(_ -> showMenuFrame(id));
        return button;
    }

    private void showMenuFrame(@NotNull final MenuIDs id) {
        Optional<JFrame> frame = Optional.ofNullable(menuFrames.get(id));

        if (frame.isEmpty()) {
            return;
        }
        frame.get().setVisible(true);
        frame.get().toFront();
    }

    //Menu Frames
    private void createMenuFrames() {

        AssignmentUIManager mainFrame = new AssignmentUIManager();

        for (MenuIDs id : MenuIDs.values()) {
            JFrame frame = switch (id) {
                case HOMEWORK -> mainFrame.createHomeworkFrame();
                default -> new JFrame(id.getDisplayName());
            };
            frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(false);
            menuFrames.put(id, frame);
        }
//        System.out.println("Menu frames have been created");
    }

    private JButton createLogoutButton() {
        JButton logout = new JButton("Logout");
        logout.setBounds(1350, 25, 100, 35);
        logout.addActionListener(_ -> {
            UserManager.getInstance().clearCurrentUser(); // practically null
            mainDashboard.dispose();
            new LoginFrame();
        });

        return logout;
    }

    //Week Plan
    private void createWeekDayPlanner() {
        for (int i = 1; i <= WEEKDAYS_AMOUNT; i += 1) {
            int tempI = i;
            List<Lesson> lessonsForDay = userLessons.stream()
                    .filter(lesson -> lesson.dayOfWeek()
                    .equals(DayOfWeek.of(tempI)))
                    .collect(Collectors.toList());

            createDayColumn(lessonsForDay, DayOfWeek.of(tempI)); //FIXME: Error hier
        }
    }

    //FIXME: Proper LessonBlock change: e.g Monday has 4 Lessons -> 5, Tuesday first Lesson gets shifted

    private void createDayColumn(final List<Lesson> lessonsForDay, DayOfWeek day) {
        int[] dayConfig = new int[]{
                5, // Monday
                3, // Tuesday
                4, // Wednesday
                3, // Thursday
                4  // Friday
        };

        int dayIndex = day.getValue() - 1;
        int lessonAmountForDay = dayConfig[dayIndex];

        int maxBlocksPerDay = Arrays.stream(dayConfig).max().orElse(0);
        int uniformHeight = WEEK_CONTAINER_HEIGHT / (maxBlocksPerDay * 2 - 3);

        JPanel dayPanel = new JPanel();
        dayPanel.setLayout(new BoxLayout(dayPanel, BoxLayout.Y_AXIS));
        dayPanel.setPreferredSize(new Dimension(DAY_COLUMN_WIDTH, 0));
        dayPanel.setMaximumSize(new Dimension(DAY_COLUMN_WIDTH, Integer.MAX_VALUE));
        weekPlanContainer.add(dayPanel);

        int lessonIdx = 0;
        for (int blockIdx = 0; blockIdx < lessonAmountForDay; blockIdx++) {
            // if Lesson isn't None, set it, else placeholder
            Lesson lesson = (lessonIdx < lessonsForDay.size())
                    ? lessonsForDay.get(lessonIdx)
                    : new Lesson(Subject.NONE,
                    new Teacher(UUID.randomUUID(), "Free", "Slot"),
                    day,
                    LocalTime.now(),
                    45);

            LessonBlock block = getLessonBlock(uniformHeight, lesson);
            lessonBlocks.add(block);
            dayPanel.add(block);
            lessonIdx++;

            // Nach jeder Lesson einen Break (außer nach der letzten)
            if (blockIdx < lessonAmountForDay - 1) {
                BreakBlock breakBlock = new BreakBlock();
                breakBlock.setPreferredSize(new Dimension(DAY_COLUMN_WIDTH, uniformHeight));
                dayPanel.add(breakBlock);
            }
        }
    }


    private @NotNull LessonBlock getLessonBlock(int uniformHeight, Lesson lesson) {
        LessonBlock block = new LessonBlock(lesson, e -> {
            var detailView = new LessonDetailView((oldValue, newValue) -> {
                userLessons.remove(oldValue);
                userLessons.add(newValue);
                saveAllLessons();
            } , lesson);
            detailView.setVisible(true);
        });

        //Creates the Lesson BLock with appropriate sizes
        block.setPreferredSize(new Dimension(DAY_COLUMN_WIDTH, uniformHeight));
        block.setMaximumSize(new Dimension(DAY_COLUMN_WIDTH, uniformHeight));
        block.setMinimumSize(new Dimension(DAY_COLUMN_WIDTH, uniformHeight));
        return block;
    }

//    public void save(Lesson lesson){
//        saveLessonData.sav
//    }

    public void saveAllLessons() {
        var user = UserManager.getInstance().getCurrentUser();
        user.ifPresent(value -> saveLessonData.saveLessons(userLessons, value));
    }


}