package de.hup.home.data.util;

import de.hup.home.enums.Subject;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

public record Lesson(Subject subject,
                     Teacher teacher,
                     DayOfWeek dayOfWeek,
                     LocalTime startTime,
                     int duration) implements CSVFormattable {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public @NotNull String toString() {
        return subject + "," +
                teacher.getUuid() + "," +
                dayOfWeek + "," +
                startTime.format(TIME_FORMATTER) + "," +
                duration;
    }

    @Override
    public String toCSVLine() {
        return toString();
    }

    public static Lesson fromCSVLine(String entry) {
        String[] parts = entry.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid Lesson CSV: " + entry);
        }

        Subject subject = Subject.valueOf(parts[0]);
        UUID teacherId = UUID.fromString(parts[1]); //NOTE: resolves teacher by ID, not yet by full object
        Teacher teacher = new Teacher(teacherId, "Unknown", "Unknown"); //placeholder, you may resolve later
        DayOfWeek dayOfWeek = DayOfWeek.valueOf(parts[2]);

        LocalTime time = LocalTime.parse(parts[3], TIME_FORMATTER);
        int duration = Integer.parseInt(parts[4]);

        return new Lesson(subject, teacher, dayOfWeek, time, duration);
    }

    public String getDisplayName() {
        return subject.getDisplayName();
    }

    public Color getColor() {
        return subject.getColor();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Lesson(Subject subject1, Teacher teacher1, DayOfWeek ofWeek, LocalTime time, int duration1))) {
            return false;
        }
        return duration == duration1 &&
                subject == subject1 &&
                Objects.equals(teacher, teacher1) &&
                dayOfWeek == ofWeek &&
                Objects.equals(startTime, time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subject, teacher, dayOfWeek, startTime, duration);
    }
}
