package edu.lab07;

import javax.swing.*;

public class Main {

    void main() {
        SwingUtilities.invokeLater(() -> new MainForm("Obliczanie pierwiastków").setVisible(true));
    }
}
