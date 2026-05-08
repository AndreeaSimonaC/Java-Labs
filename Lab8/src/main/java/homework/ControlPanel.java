package homework;

import javax.swing.*;
import java.awt.*;
import java.io.*;
//clasa pt control maze state cu butoane pt create, reset, check, save, load, export, exit
//random maze generation, reset, validare traversare
public class ControlPanel extends JPanel {
    public ControlPanel(MainFrame frame) {
        JButton create = new JButton("Create");
        JButton reset = new JButton("Reset");
        JButton check = new JButton("Check");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        JButton export = new JButton("Export PNG");
        JButton exit = new JButton("Exit");
        add(create); add(reset); add(check);
        add(save); add(load); add(export); add(exit);
        create.addActionListener(e -> frame.getCanvas().randomize());
        reset.addActionListener(e -> frame.getCanvas().resetMaze());
        check.addActionListener(e -> JOptionPane.showMessageDialog(this, frame.getCanvas().isTraversable() ? "Traversable" : "Not Traversable"));
        save.addActionListener(e -> {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("maze.ser"))) {
                out.writeObject(frame.getCanvas().getMaze());
            } catch (Exception ex) { ex.printStackTrace(); }
        });
        load.addActionListener(e -> {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("maze.ser"))) {
                frame.getCanvas().setMaze((Maze) in.readObject());
            } catch (Exception ex) { ex.printStackTrace(); }
        });
        export.addActionListener(e -> frame.getCanvas().exportImage());
        exit.addActionListener(e -> System.exit(0));
    }
}