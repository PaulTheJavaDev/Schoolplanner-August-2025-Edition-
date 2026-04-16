package de.hup.home.data.model;

import de.hup.home.data.model.exceptions.InvalidLoginException;
import de.hup.home.data.util.User;

public interface UserCredentialsHandler {

    boolean validateCredentials(User user, String hashed_Password);

    void registerUser(User user, String hashed_Password) throws InvalidLoginException;
}
