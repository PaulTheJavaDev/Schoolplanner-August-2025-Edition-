package de.hup.home.data.util;

import de.hup.home.data.model.Role;

import java.util.UUID;

public final class Student extends User {

    public Student(UUID uuid, String firstname, String lastname) {
        super(uuid, firstname, lastname, Role.STUDENT);
    }

    @Override
    public String toCSVLine() {
        return getUuid().toString() + "," +
                getFirstname() + "," +
                getLastname() + "," +
                getRole();
    }
}