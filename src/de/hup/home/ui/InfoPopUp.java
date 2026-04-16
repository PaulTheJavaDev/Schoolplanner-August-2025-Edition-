package de.hup.home.ui;

import javax.swing.*;

/**
 * Inform the User of a certain Info
 */
public class InfoPopUp {

    public enum InfoStatus {
        INFO, WARNING, ERROR
    }

    private final JDialog dialog;

    public InfoPopUp(JFrame frame, String information, InfoStatus status) {

        int messageType = switch (status) {
            case WARNING -> JOptionPane.WARNING_MESSAGE;
            case ERROR -> JOptionPane.ERROR_MESSAGE;
            default -> JOptionPane.INFORMATION_MESSAGE;
        };

        JOptionPane optionPane = new JOptionPane(information, messageType);
        dialog = optionPane.createDialog(frame, "Pop-Up");

        int seconds = 5;
        Timer timer = new Timer(seconds * 1000, _ -> dialog.dispose());
        timer.setRepeats(false);
        timer.start();
        dialog.setVisible(true);
    }

}
