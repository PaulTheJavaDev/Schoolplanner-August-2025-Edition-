package de.hup.home.data.persistence;

import de.hup.home.data.util.User;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.util.UUID;
import java.util.logging.Logger;

public class CsvUserCredentialPersistence {

    private final String filePath = "src/de/hup/home/files/user_credentials.csv";

    private final Logger logger = Logger.getLogger(getClass().getName());

    String credentials = "UUID,Username,Password";
    String[] splitCredentials = credentials.split(",");
    private final int LIMIT = splitCredentials.length;

    public void saveCredentialsForUser(@NotNull final User user,
                            @NotNull final String username,
                            @NotNull final String password) {
        // TODO: Save Username, Password and UUID to filePath
        File file = new File(filePath);

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            writer.println(credentials);


            // TODO: instead of getting the password somehow from the user that s being iterated through,
            //  we should save it at RegisterWindow input
            writer.println(
                    user.getUuid() + "," +
                            username + "," +
                            password

            );

        } catch (IOException _) {
            throw new RuntimeException("Failed to save User Credentials.");
        }
    }

    public String[] searchUserCredentialsByUUID(UUID uuid) {
        //TODO: gets Password by ust getting the users UUID

        File file = new File(filePath);

        if (!file.exists()) {
            logger.warning("User file not found: " + filePath);
            return new String[]{};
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
                /*
                parts[0] = UUID
                parts[1] = Username
                parts[2] = HashedPassword
                 */

                //TODO: nicht aus der schleife springen
                if (UUID.fromString(parts[0]).equals(uuid)) {
                    return parts;
                }
            }

            return new String[]{};

        } catch (IOException e) {
            throw new RuntimeException("Failed to load users", e);
        }
    }

    public String[] searchUserCredentialsByUsername(@NotNull final String username) {
        //TODO: gets Password by ust getting the users UUID

        File file = new File(filePath);

        if (!file.exists()) {
            logger.warning("User file not found: " + filePath);
            return new String[]{};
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
                /*
                parts[0] = UUID
                parts[1] = Username
                parts[2] = HashedPassword
                 */

                //TODO: nicht aus der schleife springen
                if (parts[1].equals(username)) {
                    return parts;
                }
            }

            return new String[]{};

        } catch (IOException e) {
            logger.severe(e.getMessage());
        }
        return new String[]{};
    }

}
