package edu.lab07;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.io.IOException;
import java.util.Locale;

public class MainForm extends JFrame {
    private JTextField numberTF;
    private JTextField precisionTF;
    private JRadioButton secondRB;
    private JRadioButton thirdRB;
    private JCheckBox logStepsCB;
    private JButton calculateBTN;
    private JButton saveParamsBTN;
    private JButton loadParamsBTN;
    private JTextArea raportArea;
    private JButton saveRaportBTN;
    private JPanel MainPanel;

    public MainForm(String title) throws HeadlessException {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(MainPanel);
        this.pack();
        this.setLocationRelativeTo(null);

        calculateBTN.addActionListener(e -> button1Click());
        saveParamsBTN.addActionListener(e -> button2Click());
        loadParamsBTN.addActionListener(e -> button3Click());
        saveRaportBTN.addActionListener(e -> button4Click());
    }

    private void button1Click(){
        raportArea.setText("");
        try {
            double number = Double.parseDouble(numberTF.getText().replaceAll(",", "."));
            double prec = Double.parseDouble(precisionTF.getText().replaceAll(",", "."));
            ServiceResult result = new ServiceSolver().calculate(
                    secondRB.isSelected() ? RootType.SQUARE : RootType.CUBIC,
                    number, prec, logStepsCB.isSelected()
            );
            raportArea.append(result.getLog());
            raportArea.append(String.format(Locale.US, "Calculated result: %.15f\n", result.getValue()));
            raportArea.append(String.format(Locale.US, "Math class result: %.15f\n", result.getLibValue()));
        } catch (IllegalArgumentException | IllegalStateException ee) {
            // NumberFormatException dziedziczy po IllegalArgumentException
            JOptionPane.showMessageDialog(this, "Error:\n" + ee.getMessage());
        }
    }
    private void button2Click(){
        try {
            new ServiceIO().saveParams(
                    new ServiceIOSettings(
                            Double.parseDouble(numberTF.getText().replace(",", ".")),
                            Double.parseDouble(precisionTF.getText().replace(",", ".")),
                            secondRB.isSelected() ? RootType.SQUARE : RootType.CUBIC,
                            logStepsCB.isSelected()
                    )
            );
            JOptionPane.showMessageDialog(this, "Configuration file saved.");
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    private void button3Click(){
        try {
            ServiceIOSettings settings = new ServiceIO().loadParams();
            numberTF.setText(String.format(Locale.US, "%f", settings.number()));
            precisionTF.setText(String.format(Locale.US, "%f", settings.precision()));
            secondRB.setSelected(settings.type() == RootType.SQUARE);
            thirdRB.setSelected(settings.type() == RootType.CUBIC);
            logStepsCB.setSelected(settings.logged());
            JOptionPane.showMessageDialog(this, "Configuration file loaded.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    private void button4Click(){
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
        fileChooser.setDialogTitle("Report file name");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text file", "txt"));
        if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            String fname = fileChooser.getSelectedFile().toString();
            try {
                ServiceIO.reportFileSave(fname, raportArea.getText());
                JOptionPane.showMessageDialog(this, "Report saved: " + fname);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error: " + fname);
            }
        }
    }

}
