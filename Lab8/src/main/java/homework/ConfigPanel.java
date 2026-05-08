package homework;

import javax.swing.*;
import java.awt.*;

//primeste input de la user, controleaza dim maze-ului, trimite date catre DrawingPanel 
public class ConfigPanel extends JPanel {
    public ConfigPanel(MainFrame frame) {
        JTextField rows = new JTextField("10", 5);
        JTextField cols = new JTextField("10", 5);
        add(new JLabel("Rows:"));
        add(rows);
        add(new JLabel("Cols:"));
        add(cols);
        JButton draw = new JButton("Draw");
        add(draw);
        draw.addActionListener(e -> frame.getCanvas().createMaze(Integer.parseInt(rows.getText()), Integer.parseInt(cols.getText())));
    }
}