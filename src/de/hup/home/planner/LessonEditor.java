package de.hup.home.planner;

import de.hup.home.data.util.Lesson;
import de.hup.home.enums.Subject;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

import static de.hup.home.planner.ui.Constants.*;

/**
 * Singleton editor for a LessonBlock.
 */
public final class LessonEditor extends JFrame {

    private static LessonEditor instance;

    private final JComboBox<Subject> lessonOptions;
    private LessonBlock currentTargetBlock = null;

    private LessonEditor() {
        setSize(LESSON_EDITOR_WIDTH, LESSON_EDITOR_HEIGHT);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
        setLayout(null);

        JLabel header = new JLabel("Edit Lesson");
        header.setFont(new Font(FONT_NAME, Font.BOLD, FONT_SIZE));
        header.setBounds(LESSON_HEADER_X, LESSON_HEADER_Y, LESSON_HEADER_WIDTH, LESSON_HEADER_HEIGHT);
        add(header);
//        System.out.println("Header was created");

        lessonOptions = new JComboBox<>(Subject.values());
        lessonOptions.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = (JLabel) new DefaultListCellRenderer()
                    .getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setText(value.getDisplayName());
            return label;
        });
        lessonOptions.setBounds(LESSON_EDITOR_OPTIONS_X, LESSON_EDITOR_OPTIONS_Y, LESSON_EDITOR_OPTIONS_WIDTH, LESSON_EDITOR_OPTIONS_HEIGHT);
//        System.out.println("Lesson Options were created");
        add(lessonOptions);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(LESSON_EDITOR_SUBMIT_X, LESSON_EDITOR_SUBMIT_Y, LESSON_EDITOR_SUBMIT_WIDTH, LESSON_EDITOR_SUBMIT_HEIGHT);


        submitButton.addActionListener(_ -> applyLessonAndHide());


//        System.out.println("Submit Button was created");
        add(submitButton);
    }

    /** Singleton access */
    public static LessonEditor getInstance() {
        if (instance == null) {
            instance = new LessonEditor();
        }
        return instance;
    }

    /** Opens the editor for a specific block */
    public void editLessonFor(@NotNull LessonBlock block) {
        currentTargetBlock = block;
        lessonOptions.setSelectedItem(block.getLesson()); //Preselect current lesson
        moveLessonEditorToProperPosition(block);
        setVisible(true);
    }

    /** Apply the selected lesson to the target block */
    private void applyLessonAndHide() {
        getCurrentTargetBlock().ifPresent(block -> {
            Subject selectedSubject = (Subject) lessonOptions.getSelectedItem();
            assert selectedSubject != null;
            block.setText(selectedSubject.getDisplayName());
            block.setBackground(selectedSubject.getColor());
            block.setOpaque(true);
            block.setContentAreaFilled(true);
            block.repaint();
        });
        setVisible(false);
    }

    public Subject getSelectedLesson() {
        return (Subject) lessonOptions.getSelectedItem(); // Returns a Subject
    }

    /** Position the editor relative to a component */
    private void moveLessonEditorToProperPosition(@NotNull Component component) {
        Point location = component.getLocationOnScreen();
        setLocation(location.x + 250, (LESSON_INFO_VIEWER_HEIGHT - LESSON_EDITOR_HEIGHT) / 2);
    }

    private Optional<LessonBlock> getCurrentTargetBlock() {
        return Optional.of(currentTargetBlock);
    }
}
