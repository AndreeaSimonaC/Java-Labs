package advanced;

import javax.swing.*;

public class ConfigPanel extends JPanel {
    public ConfigPanel(MainFrame frame) {
        JTextField rows = new JTextField("20", 5);
        JTextField cols = new JTextField("20", 5);

        add(new JLabel("Rows:"));
        add(rows);
        add(new JLabel("Cols:"));
        add(cols);

        JButton draw = new JButton("Init Grid");
        add(draw);
        //added
        draw.addActionListener(e -> frame.getCanvas().createMaze(Integer.parseInt(rows.getText()), Integer.parseInt(cols.getText())));
    }
}