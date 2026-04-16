package de.hup.home.data.model.exceptions;

public class InvalidLoginException extends RuntimeException {

    private static final String errMsg = "Invalid username or password.";

    public InvalidLoginException() {
        super(errMsg);
    }
}
