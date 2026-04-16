package de.hup.home.data.persistence;

import de.hup.home.data.util.User;
import de.hup.home.data.util.Lesson;

import java.io.*;
import java.util.*;
import java.util.logging.Logger;

/**
 * Handles Loading and Saving Lesson Data
 */
public class LessonPersistence {

    private static final String USER_LESSON_FILE_PATH = "src/de/hup/home/files/user_lessons.csv";
    private final Logger logger = Logger.getLogger(LessonPersistence.class.getName());

    // Writes full file, not just single user
    private void write(List<String> entries) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USER_LESSON_FILE_PATH, false))) {
            for (String entry : entries) {
                writer.println(entry);
            }
        } catch (IOException e) {
            logger.severe("Failed writing lessons: " + e.getMessage());
        }
    }

    public void saveLessons(List<Lesson> lessons, User user) {
        List<String> allEntries = new ArrayList<>();

        File file = new File(USER_LESSON_FILE_PATH);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String entry;
                while ((entry = reader.readLine()) != null) {
                    String[] parts = entry.split(",", 2);
                    if (!parts[0].equalsIgnoreCase(user.getUuid().toString())) {
                        allEntries.add(entry);
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        for (Lesson lesson : lessons) {
            allEntries.add(user.getUuid() + "," + lesson.toCSVLine());
        }

        write(allEntries);
    }

    public List<Lesson> loadLessonsForUser(User user) {
        List<Lesson> loadedLessons = new ArrayList<>();
        File file = new File(USER_LESSON_FILE_PATH);

        if (!file.exists()) {
            return loadedLessons;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts[0].equals(user.getUuid().toString())) {
                    loadedLessons.add(Lesson.fromCSVLine(parts[1]));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return loadedLessons;
    }
}
