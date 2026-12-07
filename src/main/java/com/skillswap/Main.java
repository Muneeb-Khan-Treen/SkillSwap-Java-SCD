package com.skillswap;

import com.formdev.flatlaf.FlatLightLaf;
import com.skillswap.util.DatabaseInitializer;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        DatabaseInitializer.init();                 // create tables on startup
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SkillSwap");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setBackground(Color.blue);
            frame.setLocationRelativeTo(null);
            frame.add(new JLabel("SkillSwap is alive!", SwingConstants.CENTER));
            frame.setVisible(true);
        });
    }
}