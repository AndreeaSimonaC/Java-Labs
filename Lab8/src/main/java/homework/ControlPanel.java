package homework;

import javax.swing.*;
import java.awt.*;
import java.io.*;
// ControlPanel is responsible for providing buttons to control the maze, such as creating a new maze, resetting, checking traversability, saving/loading, exporting, and exiting.
public class ControlPanel extends JPanel {
    // Constructor takes a reference to the GameController to call the appropriate methods when buttons are clicked.
    public ControlPanel(MainFrame frame) {
        // Create buttons for various actions and add them to the panel.
        JButton create = new JButton("Create");
        JButton reset = new JButton("Reset");
        JButton check = new JButton("Check");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        JButton export = new JButton("Export PNG");
        JButton exit = new JButton("Exit");
        add(create); add(reset); add(check);
        add(save); add(load); add(export); add(exit);
        // Add action listeners to the buttons to perform the corresponding actions when clicked.
        create.addActionListener(e -> frame.getCanvas().randomize());
        reset.addActionListener(e -> frame.getCanvas().resetMaze());
        // Check if the maze is traversable when the "Check" button is clicked and show a message dialog with the result.
        check.addActionListener(e -> JOptionPane.showMessageDialog(this, frame.getCanvas().isTraversable() ? "Traversable" : "Not Traversable"));
        // Save the maze to a file when the "Save" button is clicked.
        save.addActionListener(e -> {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("maze.ser"))) {
                out.writeObject(frame.getCanvas().getMaze());
            } catch (Exception ex) { ex.printStackTrace(); }
        });
        // Load the maze from a file when the "Load" button is clicked.
        load.addActionListener(e -> {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("maze.ser"))) {
                frame.getCanvas().setMaze((Maze) in.readObject());
            } catch (Exception ex) { ex.printStackTrace(); }
        });
        // Export the maze as a PNG image when the "Export PNG" button is clicked.
        export.addActionListener(e -> frame.getCanvas().exportImage());
        exit.addActionListener(e -> System.exit(0));
    }
}