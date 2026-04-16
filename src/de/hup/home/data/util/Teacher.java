package de.hup.home.data.util;

import de.hup.home.data.model.Role;

import java.util.UUID;

public final class Teacher extends User {

    public Teacher(UUID uuid, String firstname, String lastname) {
        super(uuid, firstname, lastname, Role.TEACHER);
    }

    @Override
    public String toCSVLine() {
        return getUuid().toString() + "," +
                getFirstname() + "," +
                getLastname() + "," +
                getRole();
    }
}