package homework;

import javax.swing.*;
import java.awt.*;
//main frame of the app, contine toate panourile, gestioneaza layout-ul, inchidere, centrare
public class MainFrame extends JFrame {
    //Drawingpanel-where the maze is drawn
    private final DrawingPanel canvas = new DrawingPanel();

    public MainFrame() {
        super("Maze Homework");

        setLayout(new BorderLayout());
        //add configuration panel to write the sizes of the maze
        add(new ConfigPanel(this), BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        add(new ControlPanel(this), BorderLayout.SOUTH);

        pack();
        //close program when exit
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //center the frame on the screen
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public DrawingPanel getCanvas() { return canvas; }

    public static void main(String[] args) { SwingUtilities.invokeLater(MainFrame::new); }
}