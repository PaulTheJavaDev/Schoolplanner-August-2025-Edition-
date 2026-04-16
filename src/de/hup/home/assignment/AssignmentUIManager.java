package de.hup.home.assignment;

import de.hup.home.data.util.Assignment;
import de.hup.home.data.util.User;
import de.hup.home.data.model.UserManager;
import de.hup.home.enums.Subject;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Optional;

import static de.hup.home.planner.ui.Constants.*;

public class AssignmentUIManager {

    private final AssignmentManager assignmentManager = new AssignmentManager();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(pattern);

    private final JTextField dueDateField = new JTextField(pattern);
    private final JComboBox<Subject> lessonComboBox = new JComboBox<>();
    private final JCheckBox completedCheckBox = new JCheckBox("Completed");
    private final JTextField notesField = new JTextField();

    private JPanel assignmentListPanel;
    private JFrame assignmentFrame;

     public JFrame createHomeworkFrame() {
         assignmentFrame = new JFrame("Assignments");
         assignmentFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
         assignmentFrame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
         assignmentFrame.setResizable(false);

         assignmentListPanel = new JPanel(null);
         assignmentListPanel.setLayout(new BoxLayout(assignmentListPanel, BoxLayout.Y_AXIS));

         assignmentFrame.add(createAssignmentsScrollPane(assignmentListPanel)); //scroll frame
         assignmentFrame.add(createSortingBox());
         assignmentFrame.add(returnToDashboardButton());

         assignmentFrame.add(createAssignmentInputPanel());
         loadAssignmentsForCurrentUser();
         return assignmentFrame;
    }

    private JScrollPane createAssignmentsScrollPane(JPanel listPanel) {
        JScrollPane scrollPane;
        scrollPane = new JScrollPane(listPanel);
        scrollPane.setBounds(VIEW_ALL_ASSIGNMENTS_X, VIEW_ALL_ASSIGNMENTS_Y,
                VIEW_ALL_ASSIGNMENTS_WIDTH, VIEW_ALL_ASSIGNMENTS_HEIGHT);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    private JButton returnToDashboardButton() {
         JButton returnButton = new JButton("Go back");
         returnButton.setBounds(1350, 25, 100, 35);
         returnButton.addActionListener(_ -> assignmentFrame.dispose());

         return returnButton;
    }

    private JComboBox<AssignmentSorter> createSortingBox() {
         JComboBox<AssignmentSorter> configs = new JComboBox<>(AssignmentSorter.values());
        configs.setBounds(SORT_CONFIGURATIONS_X, SORT_CONFIGURATIONS_Y, SORT_CONFIGURATIONS_WIDTH, SORT_CONFIGURATIONS_HEIGHT);
        configs.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = (JLabel) new DefaultListCellRenderer().getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setText(value.getName());
            return label;
        });

        configs.addActionListener(_ -> {
            AssignmentSorter selectedConfig = (AssignmentSorter) configs.getSelectedItem();
            applySorting(selectedConfig);
        });

        configs.setFocusable(false);
        return configs;
    }

    /**
     * Creator of a new AssignmentPanel
     */
    private JPanel createAssignmentInputPanel() {
        JPanel mainBackground = new JPanel(null);
        mainBackground.setBackground(ASSIGNMENT_DASHBOARD_BACKGROUND);

        //Create a new Assignment
        JPanel createAssignmentPanel = new JPanel(null);
        createAssignmentPanel.setBounds(CREATE_NEW_ASSIGNMENT_X, CREATE_NEW_ASSIGNMENT_Y, CREATE_NEW_ASSIGNMENT_WIDTH, CREATE_NEW_ASSIGNMENT_HEIGHT);
        createAssignmentPanel.setBackground(new Color(210, 210, 210));

        createAssignmentPanel.add(createAssignmentHeader());
        createAssignmentPanel.add(lessonComboBox);
        createAssignmentPanel.add(dueDateField);
        createAssignmentPanel.add(notesField);
        createAssignmentPanel.add(completedCheckBox);
        createAssignmentPanel.add(createSubmitButton());

        createLessonOptionBox();
        dueDateField.setBounds(DUE_DATE_X, DUE_DATE_Y, DUE_DATE_WIDTH, DUE_DATE_HEIGHT);
        notesField.setBounds(NOTES_X, NOTES_Y, NOTES_WIDTH, NOTES_HEIGHT);
        completedCheckBox.setBounds(CHECKBOX_X, CHECKBOX_Y, CHECKBOX_WIDTH, CHECKBOX_HEIGHT);

        mainBackground.add(createAssignmentPanel);

        return mainBackground;
    }

    private void createLessonOptionBox() {
        lessonComboBox.setModel(new DefaultComboBoxModel<>(Subject.values()));
        lessonComboBox.setBounds(LESSON_OPTIONS_X, LESSON_OPTIONS_Y,
                LESSON_OPTIONS_WIDTH, LESSON_OPTIONS_HEIGHT);
        lessonComboBox.setFocusable(false);
        lessonComboBox.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = (JLabel) new DefaultListCellRenderer()
                    .getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setText(value.getDisplayName());
            return label;
        });
    }

    private JLabel createAssignmentHeader() {
        JLabel header = new JLabel("Create Assignment");
        header.setFont(new Font("Arial", Font.BOLD, 25));
        header.setBounds(ASSIGNMENT_HEADER_X, ASSIGNMENT_HEADER_Y,
                ASSIGNMENT_HEADER_WIDTH, ASSIGNMENT_HEADER_HEIGHT);
        return header;
    }

    private JButton createSubmitButton() {
        JButton button = new JButton("Submit");
        button.setBounds(SUBMIT_BUTTON_X, SUBMIT_BUTTON_Y,
                SUBMIT_BUTTON_WIDTH, SUBMIT_BUTTON_HEIGHT);
        button.addActionListener(_ -> handleSubmit());
        return button;
    }

    private void handleSubmit() {
        Optional<Subject> selectedLesson = Optional.ofNullable((Subject) lessonComboBox.getSelectedItem());
        if (selectedLesson.isEmpty()) {
            JOptionPane.showMessageDialog(assignmentFrame, "Please select a lesson.");
            return;
        }

        String dateText = dueDateField.getText();
        if (!isValidDate(dateText)) {
            JOptionPane.showMessageDialog(assignmentFrame,
                    "Invalid date format. Please use: " + pattern);
            return;
        }

        Date dueDate = java.sql.Date.valueOf(LocalDate.parse(dateText, dateFormatter));
        Assignment data = new Assignment(selectedLesson.get(), dueDate,
                completedCheckBox.isSelected(), notesField.getText());

        if (!assignmentManager.addAssignment(data)) {
            JOptionPane.showMessageDialog(assignmentFrame,
                    "Invalid Input: Lesson.");
            return;
        }

        getCurrentUser().ifPresent(user -> {

            AssignmentPanel newAssignment = new AssignmentPanel(data, assignmentManager);
            assignmentManager.saveToCSVForUser(user);
            assignmentListPanel.add(newAssignment);

            //Sorting credentials
            newAssignment.lesson = data.subject();
            newAssignment.completed = data.completed();
            newAssignment.dueDate = data.dueDate();
        });

        assignmentListPanel.revalidate();
        assignmentListPanel.repaint();
    }

    private void loadAssignmentsForCurrentUser() {
        getCurrentUser().ifPresent(user -> {
            assignmentManager.loadFromCSVForUser(user);
            assignmentManager.getAssignments().forEach(data ->
                    assignmentListPanel.add(new AssignmentPanel(data, assignmentManager)));
            assignmentListPanel.revalidate();
            assignmentListPanel.repaint();
        });
    }

    private Optional<User> getCurrentUser() {
        return UserManager.getInstance().getCurrentUser();
    }

    private boolean isValidDate(String input) {
        try {
            LocalDate date = LocalDate.parse(input, dateFormatter);
            LocalDate today = LocalDate.now();
            return !date.isBefore(today); //returns true if date is today or in the future
        } catch (DateTimeParseException _) {
            return false;
        }
    }

    private void refreshList() {
        assignmentListPanel.removeAll();

        for (Assignment model : assignmentManager.getAssignments()) {
            assignmentListPanel.add(new AssignmentPanel(model, assignmentManager));
        }
        assignmentListPanel.revalidate(); //refresh layout
        assignmentListPanel.repaint();    //repaint for display
    }

    private void applySorting(AssignmentSorter config) {
        assignmentManager.sortAssignments(config);
        refreshList();
    }

}
