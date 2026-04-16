package de.hup.home.data.model;

import de.hup.home.data.persistence.CsvUserPersistence;
import de.hup.home.data.model.exceptions.InvalidLoginException;
import de.hup.home.data.util.User;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Optional;

/**
 * Handles basic User logic such as login/register and loading/saving user data.
 */
public final class UserManager implements UserCredentialsHandler {

    private static UserManager singletonUserManager;

    public static UserManager getInstance() {
        if (singletonUserManager == null) {
            singletonUserManager = new UserManager();
        }
        return singletonUserManager;
    }

    private final ArrayList<User> userList = new ArrayList<>();
    private Optional<User> currentUser;

    private final CsvUserPersistence userPersistence = new CsvUserPersistence();

    private UserManager() {
        loadUsersFromFile();
    }

    private void loadUsersFromFile() {
        userList.clear();
        userList.addAll(userPersistence.loadAll());
    }

    public synchronized boolean checkValidUsernameFromUser(final @NotNull User newUser) {
        boolean isUserNameFree = userList.stream()
                .noneMatch(user -> isSameUserName(user, newUser));

        if (isUserNameFree) {
            userList.add(newUser); //Only used in RegisterWindow, that's why we are immediately adding the user to the list
            userPersistence.saveAll(userList);
        }
        return isUserNameFree;
    }

    public synchronized void login(final @NotNull String username, final @NotNull String hashed_password) throws InvalidLoginException {
        var userUUID = userPersistence.getUuidFor(username);
        if (userUUID.isEmpty()) {
            throw new InvalidLoginException(); // instead of return
        }
        var tmpUser = userList.stream()
                .filter(user -> user.getUuid().equals(userUUID.get()))
                .findFirst()
                .orElseThrow(InvalidLoginException::new);

        if (validateCredentials(tmpUser, hashed_password)) {
            currentUser = Optional.ofNullable(tmpUser);
        } else {
            throw new InvalidLoginException();
        }
    }

    public void setCurrentUser(@NotNull final User user) {
        currentUser = Optional.of(user);
    }

    public Optional<User> getCurrentUser() {
        return currentUser;
    }

    public void clearCurrentUser() {
        currentUser = Optional.empty();
    }

    private static boolean isSameUserName(User firstUser, User secondUser) {
        return firstUser.getFirstname().equalsIgnoreCase(secondUser.getFirstname()); // or username field if added
    }

    @Override
    public boolean validateCredentials(User user, String hashed_Password) {
        return userPersistence.validateUserCredentials(user, hashed_Password);
    }

    @Override
    public void registerUser(User user, String hashed_Password) throws InvalidLoginException {
        // TODO: implement properly
    }
}
