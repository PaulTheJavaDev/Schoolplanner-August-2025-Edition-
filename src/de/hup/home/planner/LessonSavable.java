package de.hup.home.planner;

import de.hup.home.data.util.Lesson;

public interface LessonSavable {

    void save(Lesson oldValue, Lesson newValue);
}
