package de.hup.home.id;

public enum MenuIDs {
    HOMEWORK("Homework"),
    MISSING_CLASSES("Missing Classes"),
    EXAMS("Exams");

    private final String displayName;

    MenuIDs(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
