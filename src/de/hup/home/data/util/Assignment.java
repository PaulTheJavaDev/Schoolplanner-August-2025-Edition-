package de.hup.home.data.util;

import de.hup.home.enums.Subject;
import org.jetbrains.annotations.NotNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static de.hup.home.planner.ui.Constants.pattern;

/**
 * I am sorry
 */
public record Assignment(@NotNull Subject subject,
                         @NotNull Date dueDate,
                         boolean completed,
                         @NotNull String notes)
                              implements CSVFormattable {

    //using a relative path
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat(pattern);

    // -- Converters -- //

    // Converts data to a String | Csv format
    public String toCSVLine() {
        return String.format("%s,%s,%s,%s",
                subject.name(),
                DATE_FORMAT.format(dueDate),
                completed,
                notes.replace(",", ";"));
    }

    // Alexander, Math, 20/09/2026, false, Math is hard -> "Alexander": MATH etc.
    public static Assignment fromCSVLine(String line) throws ParseException {
        String[] parts = line.split(",", 4);

        Subject subject = Subject.valueOf(parts[0]);
        Date date = DATE_FORMAT.parse(parts[1]);
        boolean completed = Boolean.parseBoolean(parts[2]);
        String notes = parts[3];

        return new Assignment(subject, date, completed, notes);
    }
}
