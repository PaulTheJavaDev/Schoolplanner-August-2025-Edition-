package de.hup.home.data.util;

import de.hup.home.data.model.Role;

import java.text.ParseException;
import java.util.Objects;
import java.util.UUID;

/**
 * The Foundation of all User-Roles e.g. Student, Teacher
 */
public abstract sealed class User implements CSVFormattable permits Student, Teacher {

    private final UUID uuid;
    private final String firstname;
    private final String lastname;
    private final Role role;

    protected User(UUID uuid, String firstname, String lastname, Role role) {
        this.uuid = uuid;
        this.firstname = firstname;
        this.lastname = lastname;
        this.role = role;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Role getRole() {
        return role;
    }

    public static User fromCSVLine(String entry) throws ParseException {
        String[] parts = entry.split(",");
        if (parts.length < 4) {
            throw new ParseException("Invalid user line: " + entry, 0);
        }
        UUID uuid = UUID.fromString(parts[0]);
        String firstname = parts[1];
        String lastname = parts[2];
        Role role = Role.valueOf(parts[3]);

        return switch (role) {
            case STUDENT -> new Student(uuid, firstname, lastname);
            case TEACHER -> new Teacher(uuid, firstname, lastname);
            case GUEST -> null;
            case ADMIN -> null;
        };
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(uuid, user.uuid) &&
                Objects.equals(firstname, user.firstname) &&
                Objects.equals(lastname, user.lastname) &&
                role == user.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid, firstname, lastname, role);
    }
}
