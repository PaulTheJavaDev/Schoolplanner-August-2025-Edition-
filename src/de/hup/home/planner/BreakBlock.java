package de.hup.home.planner;

import javax.swing.*;
import java.awt.*;

import static de.hup.home.planner.ui.Constants.*;

/**
 * Creates a new Block with the Breaktime the user has : default = 25 minutes
 */
public class BreakBlock extends JPanel {

    private int weight = 1;

    final int breakTime = 25; //Minutes, don't do seconds or Hours cuz why would somebody have 25 * 60 Minutes Break

    public BreakBlock() {
        addInformativeText();
    }

    private void addInformativeText() {
        JLabel breakLabel = new JLabel();
        breakLabel.setText(String.format("%d Minute Break", breakTime));
        breakLabel.setVerticalAlignment(SwingConstants.CENTER);
        breakLabel.setFont(new Font("Arial", Font.BOLD, 15));
        breakLabel.setHorizontalAlignment(SwingConstants.CENTER);
        breakLabel.setBackground(TRANSPARENT);

        setBackground(TRANSPARENT);
        add(breakLabel);
        setLayout(new BorderLayout());
        add(breakLabel, BorderLayout.CENTER);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BREAK_BLOCK_WIDTH, BREAK_BLOCK_HEIGHT);
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}
