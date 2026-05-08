package homework;

import javax.swing.*;
import java.awt.*;
//clasa principala care initializeaza interfata grafica,
// contine un DrawingPanel pentru a desena maze-ul,
// un GameController pentru a gestiona logica jocului,
// un ConfigPanel pentru a seta dimensiunea maze-ului,
// si un ControlPanel pentru a controla startul si oprirea jocului

public class MainFrame extends JFrame {

    private final DrawingPanel canvas;

    private final GameController controller;

    public MainFrame() {

        super("Maze Concurrency Game");

        controller = new GameController(10,10,3);
        canvas = new DrawingPanel(controller);
        controller.setDrawingPanel(canvas);
        setLayout(new BorderLayout());
        add(new ConfigPanel(this), BorderLayout.NORTH);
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