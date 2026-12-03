package edu.lab09;

import edu.libpanel.PaintPanel;
import edu.shapes.ShapeCircle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Random;


public class MainForm extends JFrame{
    private JPanel mainPanel;
    private JPanel graphicArea;
    Document document;

    private void createUIComponents() {
        graphicArea = new PaintPanel();
    }

    public MainForm(String title) throws HeadlessException {
        super(title);
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        document = new Document((PaintPanel) graphicArea);
        Random rnd = new Random();
        int w = graphicArea.getWidth();
        int h = graphicArea.getHeight();
        for (int i = 0; i < 1000; i++) {
            document.addShape(new ShapeCircle(
                    rnd.nextInt(w), rnd.nextInt(h),
                    new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256)),
                    new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256)),
                    10 + rnd.nextInt(30)));
        }
        document.redraw();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        graphicArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                graphicAreaMousePressed(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                graphicAreaMouseReleased();
            }
        });
        graphicArea.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                graphicAreaMouseDragged(e);
            }
        });
    }

    private void graphicAreaMousePressed(MouseEvent evt) {
        if (evt.getButton() == MouseEvent.BUTTON1) {
            if (document.selectShape(evt.getX(), evt.getY()))
                document.redraw();
        }
    }

    private void graphicAreaMouseReleased() {
        document.deselectShape();
        document.redraw();
    }

    private void graphicAreaMouseDragged(MouseEvent evt) {
        document.moveSelectedTo(evt.getX(), evt.getY());
        long time = document.redraw();
        if (time > 0)
            setTitle(String.format("Kształtowniki, czas rysowania %d ms", time));
    }

}
