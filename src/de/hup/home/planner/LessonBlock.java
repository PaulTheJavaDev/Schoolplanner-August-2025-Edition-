package de.hup.home.planner;

import de.hup.home.data.util.Teacher;
import de.hup.home.data.util.Lesson;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Optional;

public class LessonBlock extends JButton {

    private Lesson lesson;
    private String teacherLabelText = "Mr. Teacher";

    private final JLabel teacherLabel = new JLabel("", SwingConstants.CENTER);

    private LessonBlock(Lesson lesson, Optional<ActionListener> actionListener) {
        this.lesson = lesson;

        setBorder(null);
        setPreferredSize(new Dimension(100, 50));
        setMaximumSize(new Dimension(100, 50));
        setMinimumSize(new Dimension(100, 50));
        setAlignmentX(Component.CENTER_ALIGNMENT);
        setLayout(new GridLayout(2, 1));

        JLabel subjectLabel = new JLabel("", SwingConstants.CENTER);
        subjectLabel.setFont(new Font("Arial", Font.BOLD, 16));
        teacherLabel.setFont(new Font("Arial", Font.BOLD, 12));

        add(subjectLabel);
        add(teacherLabel);

        setLesson(lesson);
        updateTeacherLabel();

        actionListener.ifPresent(this::addActionListener);
    }

    public LessonBlock (Lesson lesson){
        this(lesson,Optional.empty());
    }

    public LessonBlock(Lesson lesson, ActionListener updateAction) {
        this(lesson,Optional.of(updateAction));
    }

    private void updateTeacherLabel() {
        teacherLabel.setText(teacherLabelText);
    }

    private void setTeacherLabelText(Teacher teacher) {
        this.teacherLabelText = "Mr. " + teacher.getLastname();
        updateTeacherLabel();
        repaint();
    }

    void setLesson(Lesson lesson) {
        this.lesson = lesson;
        setText(lesson.getDisplayName());
        setBackground(lesson.getColor());
        setOpaque(true);
        setContentAreaFilled(true);
        repaint();
    }

    public Lesson getLesson() {
        return lesson;
    }


//    public lesson getLesson() {
//        return lesson;
//    }

//    public int getIndex() {
//        return index;
//    }

//    public void setIndex(int newIndex) {
//        index = newIndex;
//    }
}
