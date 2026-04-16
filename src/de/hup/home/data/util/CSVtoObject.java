package de.hup.home.data.util;

import java.text.ParseException;
import java.util.Optional;

public interface CSVtoObject {
    static <T extends CSVFormattable> Optional<CSVFormattable> fromCSVLine(Class<T> tClass , String entry) throws ParseException {

        if (tClass.equals(Assignment.class)) {
            return Optional.of(Assignment.fromCSVLine(entry));
        } else if (tClass.equals(User.class)) {
            return Optional.ofNullable(User.fromCSVLine(entry));
        } else if (tClass.equals(Lesson.class)) {
            return Optional.of(Lesson.fromCSVLine(entry));
        }
        return Optional.empty();
    }
}
