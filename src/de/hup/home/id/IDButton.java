package de.hup.home.id;

import javax.swing.*;

public class IDButton extends JButton {

    private final MenuIDs id;

    public IDButton(MenuIDs id, String labelText) {
        this.id = id;
        setText(labelText);
    }

    public MenuIDs getID() {
        return id;
    }

}
