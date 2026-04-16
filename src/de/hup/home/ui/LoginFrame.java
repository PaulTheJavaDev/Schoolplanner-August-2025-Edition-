package de.hup.home.ui;

import de.hup.home.data.persistence.CsvUserPersistence;
import de.hup.home.data.School;
import de.hup.home.data.model.exceptions.InvalidLoginException;
import de.hup.home.data.model.UserManager;
import de.hup.home.planner.GuestPlannerDashboard;
import de.hup.home.planner.StudentPlannerDashBoard;
import de.hup.home.planner.TeacherPlannerDashboard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

import static de.hup.home.planner.ui.Constants.*;

/**
 * Handles the Login Frame
 */
public class LoginFrame {

    private final ClearOnClickTextField usernameField;
    private final ClearOnClickTextField passwordField;

    private final JFrame mainFrame;

    /**
     * Instantiates the LoginFrame Process
     */
    public LoginFrame() {

        //Main UI-Element creation
        mainFrame = createMainFrame();

        JPanel buttonPanel = new JPanel(null);

        usernameField = new ClearOnClickTextField("Username", buttonPanel, CREDENTIAL_FIELDS_X, USERNAME_FIELD_Y);
        passwordField = new ClearOnClickTextField("Password", buttonPanel, CREDENTIAL_FIELDS_X, PASSWORD_FIELD_Y);

        JComboBox<School> schoolOptions = new JComboBox<>(School.values());
        schoolOptions.setBounds(700, USERNAME_FIELD_Y, 250, 100);
        schoolOptions.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = (JLabel) new DefaultListCellRenderer().getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setText(value.getName());
            return label;
        });
        schoolOptions.setFocusable(false);

        buttonPanel.add(createButton("Login", _ -> handleLogin(), LOGIN_BUTTON_X));
        buttonPanel.add(createButton("Move to Register", _ -> register(), REGISTER_BUTTON_X)); //TODO: open register Window

        JPanel accountPanel = new JPanel();
        accountPanel.setLayout(new BoxLayout(accountPanel, BoxLayout.X_AXIS));
        accountPanel.setBounds(175, 75, 600, 150);

        //mainFrame.add(accountPanel);
        //mainFrame.add(schoolOptions);
        mainFrame.add(buttonPanel);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    //Creates main Container, stays
    private JFrame createMainFrame() {
        JFrame frame = new JFrame("Login");
        frame.setSize(LOGIN_FRAME_WIDTH, LOGIN_FRAME_HEIGHT);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JLabel header = createHeader();
        frame.add(header);
        frame.add(createDevLogin());

        return frame;
    }

    //Creates Header, stays
    private JLabel createHeader() {
        JLabel header = new JLabel("Login");
        header.setFont(new Font("Arial", Font.BOLD, 30));

        header.setBounds(LOGIN_HEADER_X, LOGIN_HEADER_Y, LOGIN_HEADER_WIDTH, LOGIN_HEADER_HEIGHT);

        return header;
    }

    private JButton createButton(String label, ActionListener listener, int xPosition) {
        JButton button = new JButton(label);
        button.setBounds(xPosition, MAIN_FRAME_BUTTONS_Y, MAIN_FRAME_BUTTONS_WIDTH, MAIN_FRAME_BUTTONS_HEIGHT);
        button.addActionListener(listener);
        return button;
    }

    private void handleLogin() {
        // System.out.println("Password input: " + password);
        // System.out.println("Password Hash value: "+ CsvUserPersistence.sha256(password));


        String username = usernameField.getText().trim();
        String hashed_password = CsvUserPersistence.sha256(passwordField.getText().trim());

        try {
            UserManager.getInstance().login(username, hashed_password); //TODO: why a hashed password for a login and no other credentials?
            var user = UserManager.getInstance().getCurrentUser();
            if (user.isPresent()){
                switch (user.get().getRole()) {
                    case STUDENT -> new StudentPlannerDashBoard();
                    case TEACHER -> new TeacherPlannerDashboard();
                    case GUEST -> new GuestPlannerDashboard();
            }
            mainFrame.dispose();
           }
        } catch (InvalidLoginException e) {
            new InfoPopUp(mainFrame, e.getLocalizedMessage(), InfoPopUp.InfoStatus.ERROR);
        }
    }

    private void register() {
        new RegisterWindow();
        mainFrame.dispose();
    }

    private JButton createDevLogin() {
        JButton devButton = new JButton("Dev");
        devButton.setBounds(LOGIN_BUTTON_X - 93, MAIN_FRAME_BUTTONS_Y + 2, 85, 45);
        devButton.addActionListener(_ -> {
            UserManager.getInstance().login("w", CsvUserPersistence.sha256("w"));
            new StudentPlannerDashBoard();
            mainFrame.dispose();
        });

        return devButton;
    }
}
