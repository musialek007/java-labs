package edu.lab08;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainForm form = new MainForm("Momenty bezwładności");
            form.setVisible(true);
        });
    }
}
