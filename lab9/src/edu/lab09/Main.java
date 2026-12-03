package edu.lab09;

import javax.swing.*;

public class Main {

    void main() {
        SwingUtilities.invokeLater(() -> new MainForm("Lab09").setVisible(true));
    }
}
