package compulsory;

import javax.swing.*;
import java.awt.*;

public class ConfigPanel extends JPanel {
    private final JTextField rowsField = new JTextField("10", 5);
    private final JTextField colsField = new JTextField("10", 5);

    public ConfigPanel(MainFrame frame) {
        setLayout(new FlowLayout());

        add(new JLabel("Rows:"));
        add(rowsField);

        add(new JLabel("Cols:"));
        add(colsField);

        JButton drawButton = new JButton("Draw");
        add(drawButton);

        drawButton.addActionListener(e -> {
            int rows = Integer.parseInt(rowsField.getText());
            int cols = Integer.parseInt(colsField.getText());
            frame.getCanvas().createGrid(rows, cols);
        });
    }
}