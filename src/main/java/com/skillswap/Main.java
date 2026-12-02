package com.skillswap;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup();                       // modern look
        SwingUtilities.invokeLater(() -> {          // Swing must start on its own thread
            JFrame frame = new JFrame("SkillSwap");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);      // centre on screen
            frame.add(new JLabel("SkillSwap is alive!", SwingConstants.CENTER));
            frame.setVisible(true);
        });
    }
}