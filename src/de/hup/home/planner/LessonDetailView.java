package de.hup.home.planner;

import de.hup.home.data.util.Lesson;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;

import static de.hup.home.planner.ui.Constants.*;

public class LessonDetailView extends JFrame {

    private final JTextField teacherField;
    private int clickCount = 0;
    // private LessonBlock currentBlock;
    public final LessonBlock previewBlock;
    private final LessonSavable lessonSavable;

    private Lesson lesson;
    private final Lesson oldLesson;


    LessonDetailView(LessonSavable lessonSavable, Lesson lesson) {
        this.lessonSavable = lessonSavable;
        this.lesson = lesson;
        this.oldLesson = lesson;
//        this.currentBlock = new LessonBlock(lesson);

        setSize(new Dimension(LESSON_INFO_VIEWER_WIDTH, LESSON_INFO_VIEWER_HEIGHT));
        setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                LessonEditor.getInstance().dispose();
            }
        });

        previewBlock = new LessonBlock(lesson); //default Index
        previewBlock.setBounds(PREVIEW_BLOCK_X, PREVIEW_BLOCK_Y, PREVIEW_BLOCK_WIDTH, PREVIEW_BLOCK_HEIGHT);
        previewBlock.setFont(new Font(FONT_NAME, Font.BOLD, FONT_SIZE));

        teacherField = createTeacherInput();
        JButton submitButton = createSubmitButton();

        add(createHeader());
        add(previewBlock);
        add(teacherField);
        add(submitButton);

        previewBlock.addActionListener(_ -> LessonEditor.getInstance().editLessonFor(previewBlock));
    }

    /**
     * Load a specific lesson block into the viewer
     */
//    public void loadLessonIntoViewer(LessonBlock block) {
//        currentBlock = block;
//
//        // Update previewBlock immediately
//        previewBlock.setLesson(block.getLesson());
//        previewBlock.setTeacherName("");
//        previewBlock.setIndex(currentBlock.getIndex());
//        previewBlock.repaint();
//
//        teacherField.setText("Mr. Teacher");
//
//        setVisible(true);
//    }

    private JLabel createHeader() {
        JLabel header = new JLabel("View Lesson Properties", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setBounds(0, 0, LESSON_INFO_VIEWER_WIDTH, 75);
        return header;
    }

    private JTextField createTeacherInput() {
        JTextField field = new JTextField();
        field.setBounds(TEACHER_INPUT_FIELD_X, TEACHER_INPUT_FIELD_Y, TEACHER_INPUT_FIELD_WIDTH, TEACHER_INPUT_FIELD_HEIGHT);
        field.setFont(new Font("Arial", Font.PLAIN, 20));
        field.setBackground(ASSIGNMENT_DASHBOARD_BACKGROUND);
        field.setBorder(new LineBorder(TRANSPARENT));
//      TODO: On teacher input, set the teacherLabel to the Teachers name
//        field.addActionListener(_ -> {
//            currentBlock.setTeacherName(field.getText());
//            currentBlock.repaint();
//            setVisible(false);
//        });

        field.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (clickCount == 0) {
                    field.setText("");
                    clickCount++;
                }
            }
        });

        return field;
    }

    private JButton createSubmitButton() {
        JButton submitLessonChanges = new JButton("Submit");
        submitLessonChanges.setFont(new Font(FONT_NAME, Font.BOLD, 15));
        submitLessonChanges.setBounds(SUBMIT_LESSON_CHANGES_X, SUBMIT_LESSON_CHANGES_Y, SUBMIT_LESSON_CHANGES_WIDTH, SUBMIT_LESSON_CHANGES_HEIGHT);

        // On SubmitButton press: Apply new changes + save data
        submitLessonChanges.addActionListener(_ -> {
            lessonSavable.save(oldLesson, lesson);
            dispose();
        });

        return submitLessonChanges;
    }
}
