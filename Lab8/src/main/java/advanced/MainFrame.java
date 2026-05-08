package advanced;

import javax.swing.*;
import java.awt.*;
//same cu homework, dar cu animatie pt generare maze folosind DFS si slider pt controlul vitezei animatiei
public class MainFrame extends JFrame {

    private final DrawingPanel canvas = new DrawingPanel();

    public MainFrame() {
        super("Maze Advanced - DFS Animation");

        setLayout(new BorderLayout());

        add(new ConfigPanel(this), BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        add(new ControlPanel(this), BorderLayout.SOUTH);

        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public DrawingPanel getCanvas() { return canvas; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}