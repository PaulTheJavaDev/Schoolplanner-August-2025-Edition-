package de.hup.home.data.model;

/**
 * Handles all possible Roles
 * Used to determine the according Dashboard
 */
public enum Role {
    STUDENT, TEACHER, GUEST, ADMIN;

    public static String getRawValueFor(Role role) {
        return String.valueOf(role).toLowerCase();
    }
}