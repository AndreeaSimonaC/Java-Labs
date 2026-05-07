package compulsory;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final DrawingPanel canvas;

    public MainFrame() {
        super("Maze Generator");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        canvas = new DrawingPanel();
        ConfigPanel configPanel = new ConfigPanel(this);
        ControlPanel controlPanel = new ControlPanel(this);

        add(configPanel, BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public DrawingPanel getCanvas() {
        return canvas;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}