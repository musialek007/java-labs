package edu.lab08;

import edu.libpanel.PaintPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;

public class MainForm extends JFrame {
    private JPanel mainPanel;
    private JComboBox<String> solidCB;
    private JTable dataTB;
    private JButton calculateBTN;
    private JLabel resultLB;
    private JPanel picturePanel;

    private AbstractSolid[] solids;

    private void createUIComponents() {
        picturePanel = new PaintPanel();
    }


    private void buildUI() {
        createUIComponents();
        picturePanel.setPreferredSize(new Dimension(480, 480));

        solidCB = new JComboBox<>(new String[]{
                "Kula", "Powłoka kulista", "Stożek", "Walec", "Rura kołowa", "Prostopadłościan"});
        dataTB = new JTable();
        calculateBTN = new JButton("Oblicz");
        resultLB = new JLabel("I = ");

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setPreferredSize(new Dimension(240, 480));
        left.add(new JLabel("Wybór bryły"));
        left.add(solidCB);
        left.add(new JLabel("Parametry"));
        left.add(new JScrollPane(dataTB));
        left.add(calculateBTN);
        left.add(new JLabel("WYNIK"));
        left.add(resultLB);

        mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        mainPanel.add(left, BorderLayout.WEST);
        mainPanel.add(picturePanel, BorderLayout.CENTER);
    }

    public MainForm(String title) {
        super(title);
        buildUI();

        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);

        solids = new AbstractSolid[6];
        solids[0] = new Ball(3, 2);
        solids[1] = new Sphere(3, 2);
        solids[2] = new Cone(4, 3);
        solids[3] = new Cylinder(5, 3);
        solids[4] = new Tube(6, 5, 2);
        solids[5] = new Cuboid(7, 4, 3);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent we) { frameOpened(); }
        });
        solidCB.addActionListener(e -> solidCBActionPerformed());
        calculateBTN.addActionListener(e -> calculateBTNActionPerformed());
    }

    void frameOpened() {
        solidCB.setSelectedIndex(0);
        SwingGUIAdapter.objectToTable(solids[0], dataTB);
        calculateBTNActionPerformed();
    }

    void solidCBActionPerformed() {
        int idx = solidCB.getSelectedIndex();
        if (idx < 0) return;
        String s = String.format("/resource/%d.png", idx);
        URL imageURL = MainForm.class.getResource(s);
        if (imageURL != null) {
            if (picturePanel instanceof PaintPanel pp) {
                pp.assignDrawing(new ImageIcon(imageURL).getImage());
            }
        }
        picturePanel.repaint();
        SwingGUIAdapter.objectToTable(solids[idx], dataTB);
        calculateBTNActionPerformed();
    }

    void calculateBTNActionPerformed() {
        int idx = solidCB.getSelectedIndex();
        if (idx < 0) return;
        if (dataTB.isEditing()) dataTB.getCellEditor().stopCellEditing();
        try {
            SwingGUIAdapter.tableToObject(dataTB, solids[idx]);
            resultLB.setText(String.format("I = %8.3f", solids[idx].calculateMoment()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Błędna wartość:\nParametr musi być liczbą całkowitą.");
            resultLB.setText("I = ???");
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(this, "Błędna wartość:\n" + e.getMessage());
            resultLB.setText("I = ???");
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(this, "Przekroczony zakres obliczeń:\n" + e.getMessage());
            resultLB.setText("I = ???");
        }
    }
}
