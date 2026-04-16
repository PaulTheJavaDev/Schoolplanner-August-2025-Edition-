package de.hup.home.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import static de.hup.home.planner.ui.Constants.*;

public class ClearOnClickTextField extends JTextField {

    private int fieldHeight = FIELD_HEIGHT;
    private int fieldWidth = FIELD_WIDTH;
    private final String placeholder;

    public ClearOnClickTextField(String label, JComponent panelToBeAdded, int xAxisPosition, int yAxisPosition) {
        super(label);
        this.placeholder = label;

        this.setFont(new Font("Arial", Font.PLAIN, 20));
        this.setBounds(xAxisPosition, yAxisPosition, fieldWidth, fieldHeight);
        setFocusable(true);

        this.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (getText().equals(placeholder)) {
                    setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getText().isEmpty()) {
                    setText(placeholder);
                }
            }
        });

        panelToBeAdded.add(this);
    }

    public void setFieldHeight(int newHeight) {
        fieldHeight = newHeight;
        this.setSize(fieldWidth, newHeight);
    }
}