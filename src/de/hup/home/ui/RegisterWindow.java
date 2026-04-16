package de.hup.home.ui;

import de.hup.home.data.util.Student;
import de.hup.home.data.util.User;
import de.hup.home.data.model.UserManager;
import de.hup.home.planner.StudentPlannerDashBoard;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

import static de.hup.home.planner.ui.Constants.*;

public class RegisterWindow {

    private final ClearOnClickTextField usernameField;
    private final ClearOnClickTextField passwordField;
    private final ClearOnClickTextField firstNameField;
    private final ClearOnClickTextField lastNameField;
    private final JFrame mainFrame;

    private final Logger logger = Logger.getLogger(this.getClass().getName());

    public RegisterWindow() {
        logger.setLevel(Level.ALL);
        mainFrame = new JFrame("Register");
        mainFrame.setSize(new Dimension(REGISTER_FRAME_WIDTH, REGISTER_FRAME_HEIGHT));
        mainFrame.setResizable(false);
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setLayout(null);
        mainFrame.setLocationRelativeTo(null);

        // Main container panel
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(null);
        mainContainer.setBounds(0, 0, REGISTER_FRAME_WIDTH, REGISTER_FRAME_HEIGHT);
        mainContainer.setBackground(TRANSPARENT);

        mainContainer.add(createHeader());

        usernameField = new ClearOnClickTextField("Username", mainContainer, CREDENTIAL_FIELDS_X, USERNAME_FIELD_Y + 150);
        passwordField = new ClearOnClickTextField("Password", mainContainer, CREDENTIAL_FIELDS_X, PASSWORD_FIELD_Y + 150);
        firstNameField = new ClearOnClickTextField("First Name", mainContainer, CREDENTIAL_FIELDS_X, USERNAME_FIELD_Y + 75);
        lastNameField = new ClearOnClickTextField("Last Name", mainContainer, CREDENTIAL_FIELDS_X, PASSWORD_FIELD_Y + 10);

        firstNameField.setFieldHeight(30);
        lastNameField.setFieldHeight(30);

        mainContainer.add(createButton("Back to Login", _ -> handleLogin(), REGISTER_BUTTON_X));
        mainContainer.add(createButton("Register", _ -> register(), LOGIN_BUTTON_X));

        //Image Holder
        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(CREDENTIAL_FIELDS_X, 125, FIELD_WIDTH, 200); //adjust size and position as needed
        imagePanel.setOpaque(false);
        mainContainer.add(imagePanel);

        createImages(imagePanel);

        mainFrame.add(mainContainer);
        mainFrame.setVisible(true);
    }

    private JPanel createHeader() {
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setBounds(0, LOGIN_HEADER_Y, REGISTER_FRAME_WIDTH, 50);
        headerPanel.setOpaque(false);

        JLabel header = new JLabel("Register");
        header.setFont(new Font("Arial", Font.BOLD, 30));
        headerPanel.add(header);
        return headerPanel;
    }

    /**
     * Creates the images with labels under each
     */
    private void createImages(JPanel panelToBeAdded) {
        String[] imagePaths = {
                "src/de/hup/home/images/Guest.png",
                "src/de/hup/home/images/Student.png"
        };

        ImageCreator creator = new ImageCreator();

        //Use a grid layout instead of manual bounds
        JPanel imagesContainer = new JPanel(new GridLayout(1, imagePaths.length, 20, 0));
        imagesContainer.setOpaque(false);

        for (String path : imagePaths) {
            ImageIcon icon = creator.createImage(new File(path));

            JButton imageButton = new JButton(icon);
            imageButton.setName(new File(path).getName().replaceFirst("[.][^.]+$", "")); //cut extension
            imageButton.setBorderPainted(false);
            imageButton.setContentAreaFilled(false);
            imageButton.setFocusPainted(false);
            imageButton.setRolloverEnabled(false); //prevent hover repaint bug - nvm

            assignProperBehaviour(imageButton);

            JLabel label = new JLabel(imageButton.getName(), SwingConstants.CENTER);

            JPanel imagePanel = new JPanel();
            imagePanel.setLayout(new BoxLayout(imagePanel, BoxLayout.Y_AXIS));
            imagePanel.setOpaque(false);

            imageButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);

            imagePanel.add(imageButton);
            imagePanel.add(Box.createVerticalStrut(5));
            imagePanel.add(label);

            imagesContainer.add(imagePanel);
        }

        // instead of setBounds, use proper layout
        panelToBeAdded.setLayout(new BorderLayout());
        panelToBeAdded.add(imagesContainer, BorderLayout.CENTER);
    }


    private void assignProperBehaviour(@NotNull JButton imageButton) {
        switch (imageButton.getName()) {
            case "Student" -> imageButton.addActionListener(_ -> {
                imageButton.repaint();
//                System.out.println("Student was Pressed");
            });
            case "Guest" -> imageButton.addActionListener(_ -> {
                imageButton.repaint();
//                System.out.println("Guest button was pressed");
            });
//            default -> System.out.println("received other type of Image name.");
        }
    }

    private JButton createButton(String label, ActionListener listener, int xPosition) {
        JButton button = new JButton(label);
        button.setBounds(xPosition, MAIN_FRAME_BUTTONS_Y  + 150, MAIN_FRAME_BUTTONS_WIDTH, MAIN_FRAME_BUTTONS_HEIGHT);
        button.addActionListener(listener);
        return button;
    }

    private void handleLogin() {
        new LoginFrame();
        mainFrame.dispose();
    }

    private void register() {
//        System.out.println("Register was clicked");
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim(); //TODO: get the hashed version instead of storing the plain password

        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();

        logger.warning("FirstName: " + firstNameField.getText() + " | LastName: " + lastNameField.getText() + "\n" +
                "Username: " + username + " | Password: " + password);

        if (username.isEmpty() || password.isEmpty() || firstNameField.getText().isEmpty() || lastNameField.getText().isEmpty()) {
            new InfoPopUp(mainFrame, "Please enter all the credentials", InfoPopUp.InfoStatus.WARNING);
            logger.finer("Some Field was empty");
            return;
        }
        if (username.equalsIgnoreCase("Username") || firstNameField.getText().equalsIgnoreCase("First Name") || lastNameField.getText().equalsIgnoreCase("Last Name")) {
            new InfoPopUp(mainFrame, "Please don't use the given credentials. Use your own.", InfoPopUp.InfoStatus.ERROR);
            return;
        }

        User pendingUser = new Student(UUID.randomUUID(), firstName, lastName);

        // TODO: fix the checking process
        // FIXME: In StudentPlannerDashBoard the LessonList of the current User is being sorted by e.g LessonStartTime.
        //  This throws an error because I haven implemented that feature yet.
        //  Going right to work


        if ( UserManager.getInstance().checkValidUsernameFromUser(pendingUser) ) {

            UserManager.getInstance().setCurrentUser(pendingUser); // No longer pending, but rather in use now
            new InfoPopUp(mainFrame, "Registration successful!", InfoPopUp.InfoStatus.INFO);
            new StudentPlannerDashBoard(); // FIXME: Error on here, not really identifiable yet
            mainFrame.dispose();

        } else {
            new InfoPopUp(mainFrame, "Username is already taken!", InfoPopUp.InfoStatus.WARNING);
        }
    }
}
