package de.hup.home.assignment;

public enum AssignmentSorter {
    NONE("None"),
    LESSON("Lesson"),
    DUE_DATE("Due Date"),
    COMPLETED("Completed");

    private final String name;

    AssignmentSorter(final String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}
