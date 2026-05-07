package homework;

import javax.swing.*;
import java.awt.*;

// ConfigPanel is responsible for taking user input to configure the maze dimensions and triggering the maze drawing.
public class ConfigPanel extends JPanel {
    // Constructor takes a reference to the MainFrame to call the maze drawing method when the user clicks the "Draw" button.
    public ConfigPanel(MainFrame frame) {
        //  Create text fields for rows and columns with default values of 10.
        JTextField rows = new JTextField("10", 5);
        JTextField cols = new JTextField("10", 5);
        // Add labels and text fields to the panel.
        add(new JLabel("Rows:"));
        add(rows);
        add(new JLabel("Cols:"));
        add(cols);
        // Create a "Draw" button and add it to the panel.
        JButton draw = new JButton("Draw");
        add(draw);
        // Add an action listener to the "Draw" button to trigger the maze drawing with the specified dimensions.
        draw.addActionListener(e -> frame.getCanvas().createMaze(Integer.parseInt(rows.getText()), Integer.parseInt(cols.getText())));
    }
}