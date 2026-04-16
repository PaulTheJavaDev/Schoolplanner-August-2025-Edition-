package de.hup.home.data.util;

public sealed interface CSVFormattable permits User, Lesson, Assignment {
    String toCSVLine();
}

