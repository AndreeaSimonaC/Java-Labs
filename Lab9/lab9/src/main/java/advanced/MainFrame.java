package advanced;

import javax.swing.*;
import java.awt.*;
//same cu homework, dar cu animatie pt generare maze folosind DFS si slider pt controlul vitezei animatiei
public class MainFrame extends JFrame {

    private final DrawingPanel canvas;
    private final GameController controller;

    public MainFrame() {
        super("Maze Concurrency Game");
        controller = new GameController(10, 10, 3);
        canvas = new DrawingPanel(controller);
        controller.setDrawingPanel(canvas);
        setLayout(new BorderLayout());
        add(new ConfigPanel(this),BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        add(new ControlPanel(controller), BorderLayout.SOUTH);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public DrawingPanel getCanvas() { return canvas; }
    public GameController getController() { return controller; }
}