package de.hup.home.enums;

import java.awt.*;

public enum Subject {

    NONE("None", new Color(220, 220, 220)),
    MATH("Math", new Color(51, 131, 255)),
    HISTORY("History", new Color(255, 136, 0)),
    ENGLISH("English", new Color(255, 234, 0)),
    SPANISH("Spanish", new Color(0, 255, 217)),
    GERMAN("German", new Color(255, 0, 0)),
    SCIENCE("Science", new Color(0, 221, 38)),
    RELIGION("Religion", new Color(205, 0, 205)),
    COMPUTER_SCIENCE("Computer Science", new Color(242, 255, 120)),
    PHYSICAL_EDUCATION("Physical education", new Color(255, 255, 255));

    private final String displayName;
    private final Color color;

    Subject(String displayName, Color color) {
        this.displayName = displayName;
        this.color = color;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Color getColor() {
        return color;
    }
}
