package advanced;

import javax.swing.*;
//changed
public class ControlPanel extends JPanel {

    public ControlPanel(MainFrame frame) {

        JButton generate = new JButton("Generate (DFS)");
        JButton reset = new JButton("Reset");

        JSlider speed = new JSlider(1, 100, 20);
        speed.setToolTipText("Speed");

        add(generate);
        add(reset);
        add(new JLabel("Speed:"));
        add(speed);

        generate.addActionListener(e -> frame.getCanvas().generateDFSAnimated());
        reset.addActionListener(e -> frame.getCanvas().resetMaze());
        speed.addChangeListener(e -> frame.getCanvas().setDelay(speed.getValue()));
    }
}