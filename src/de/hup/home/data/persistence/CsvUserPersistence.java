package de.hup.home.data.persistence;

import de.hup.home.data.Persistable;
import de.hup.home.data.util.Student;
import de.hup.home.data.util.Teacher;
import de.hup.home.data.util.User;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Handles persistence of User data in CSV format.
 */
public class CsvUserPersistence implements Persistable<User> {

    private final CsvUserCredentialPersistence csvUserCredentialPersistence = new CsvUserCredentialPersistence();

    private static final String USERFILEPATH = "src/de/hup/home/files/users.csv";
    private static final Logger logger = Logger.getLogger(CsvUserPersistence.class.getName());

    // -- Limit -- //
    String credentials = "UUID,First_Name,Last_Name,Role";
    String[] splitCredentials = credentials.split(",");
    private final int LIMIT = splitCredentials.length;

    @Override
    public void saveAll(List<User> users) {
        File file = new File(USERFILEPATH);

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // header
            writer.println(credentials);

            for (User user : users) {
                writer.println(user.getUuid() + "," +
                        user.getFirstname() + "," +
                        user.getLastname() + "," +
                        user.getRole());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to save users.", e);
        }
    }

    @Override
    public List<User> loadAll() {
        List<User> users = new ArrayList<>();
        File file = new File(USERFILEPATH);

        if (!file.exists()) {
            logger.warning("User file not found: " + USERFILEPATH);
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                String[] parts = line.split(",", LIMIT);

                if (parts.length != LIMIT) {
                    logger.warning("Skipping invalid length line: " + line);
                    continue;
                }

                UUID uuid = UUID.fromString(parts[0]);  // UUID
                String firstName = parts[1];            // First Name
                String lastName = parts[2];             // Last Name
                String role = parts[3];                 // Role as a String

                //logger.warning("DEBUG | UUID: " + uuid + " | First Name: " + firstName + " | Last Name: " + lastName + " | Role: " + role);

                switch (role.toLowerCase()) {
                    case "student" -> users.add(new Student(uuid, firstName, lastName));
                    case "teacher" -> users.add(new Teacher(uuid, firstName, lastName));
                    default -> logger.warning("Unknown role: " + role);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load users", e);
        }

        return users;
    }

    public static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0'); // leading zero
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<UUID> getUuidFor(@NotNull final String username){
        var credentials = csvUserCredentialPersistence.searchUserCredentialsByUsername(username);
        if (credentials.length == 3) {
            return Optional.of(UUID.fromString(csvUserCredentialPersistence.searchUserCredentialsByUsername(username)[0]));
        }
        return Optional.empty();
    }

    public boolean validateUserCredentials(@NotNull final User user, @NotNull final String hashed_Password) {

        /*
        We get a user and a hashed password.
        1. Look into the user credentials by getting the UUID from the user parameter.
        2. Compare that stored password (should already be a hashed String) with the hashed_Password
         */

        String[] searchCredentials = csvUserCredentialPersistence.searchUserCredentialsByUUID(user.getUuid());

        if (searchCredentials.length < 3) return false;

        return searchCredentials[2].equals(hashed_Password);
    }
}
