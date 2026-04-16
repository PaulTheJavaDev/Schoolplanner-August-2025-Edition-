package de.hup.home.assignment;

import de.hup.home.data.util.Assignment;
import de.hup.home.data.util.User;
import de.hup.home.data.model.UserManager;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.text.ParseException;
import java.util.*;

/**
 * AssignmentManager
 */
public class AssignmentManager {

    // using relative path (universal)
    private final String filePath = "src/de/hup/home/files/assignments.csv";
    private final List<Assignment> ASSIGNMENTS_LIST = new ArrayList<>(); // holds all Assignments

    boolean addAssignment(Assignment data) {
        if (!isValid(data)) return false;
        ASSIGNMENTS_LIST.add(data);
        return true;
    }

    /**
     * Update an existing assignment (replace the first matching oldData).
     * Returns true if replaced, false if oldData not found.
     */
    boolean updateAssignment(@NotNull final Assignment oldData, @NotNull final Assignment newData) {
        if (!isValid(newData)) return false;
        int index = ASSIGNMENTS_LIST.indexOf(oldData);
        if (index >= 0) {
            ASSIGNMENTS_LIST.set(index, newData);
            return true;
        }
        return false;
    }

    public void removeAssignment(@NotNull final Assignment data) {
        ASSIGNMENTS_LIST.remove(data);
        var user = UserManager.getInstance().getCurrentUser();
        user.ifPresent(this::saveToCSVForUser);
    }

    public List<Assignment> getAssignments() {
        return Collections.unmodifiableList(ASSIGNMENTS_LIST);
    }

    // save current user's assignments into the universal file
    public void saveToCSVForUser(User user) {
        File file = new File(filePath);

        List<String> allLines = new ArrayList<>();
        String header = "uuid,lesson,date,completed,notes";

        // Only replaces the current user's data
        if (file.exists()) {
            allLines.add(header);
            allLines.addAll(readOtherUsersLines(file, user));
        } else {
            allLines.add(header);
        }

        // add the current user's updated assignments
        allLines.addAll(assignmentsToCSV(user));

        // Write all lines back
        writeAllLines(file, allLines);
    }

    private List<String> readOtherUsersLines(File file, User user) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) { // skip original header
                    isHeader = false;
                    continue;
                }
                String[] parts = line.split(",", 2);
                // keep all lines that don't belong to this user's UUID
                if (!parts[0].equalsIgnoreCase(user.getUuid().toString())) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return lines;
    }

    private List<String> assignmentsToCSV(User user) {
        List<String> csvLines = new ArrayList<>();
        for (Assignment data : ASSIGNMENTS_LIST) {
            if (isValid(data)) {
                csvLines.add(user.getUuid() + "," + data.toCSVLine());
            }
        }
        return csvLines;
    }

    private void writeAllLines(File file, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // load assignments for a specific user from the universal file
    public void loadFromCSVForUser(User user) {
        ASSIGNMENTS_LIST.clear();
        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                // skip header
                if (firstLine && line.trim().toLowerCase().startsWith("uuid,")) {
                    firstLine = false;
                    continue;
                }
                firstLine = false;

                String[] parts = line.split(",", 2);
                // only load lines belonging to this user's UUID
                if (!line.startsWith(user.getUuid().toString() + ",") || parts.length < 2) {
                    continue;
                }

                handlingBriefDataSave(parts);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Extension of: loadFromCSVForUser | saves the user data
    private void handlingBriefDataSave(String[] parts) {
        try {
            Assignment data = Assignment.fromCSVLine(parts[1]);
            if (isValid(data)) {
                ASSIGNMENTS_LIST.add(data);
            }
        } catch (ParseException | IllegalArgumentException ex) {
            ex.printStackTrace();
        }
    }

    // basic validation rules of Assignment-Data
    private boolean isValid(@NotNull final Assignment data) {
        if (data.notes().trim().isEmpty() || data.notes().equalsIgnoreCase("Notes...")) {
            return false;
        }
        return !data.subject().getDisplayName().equals("+");
    }

    void sortAssignments(AssignmentSorter config) {
        Comparator<Assignment> comparator = switch (config) {
            case LESSON -> Comparator.comparing(a -> a.subject().ordinal());
            case DUE_DATE -> Comparator.comparing(Assignment::dueDate);
            case COMPLETED -> Comparator.comparing(Assignment::completed);
            default -> (a, b) -> 0;
        };
        ASSIGNMENTS_LIST.sort(comparator);
    }
}
