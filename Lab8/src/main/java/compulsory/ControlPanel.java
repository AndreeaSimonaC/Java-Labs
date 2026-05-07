package compulsory;


import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    public ControlPanel(MainFrame frame) {
        setLayout(new FlowLayout());

        JButton createBtn = new JButton("Create");
        JButton resetBtn = new JButton("Reset");
        JButton exitBtn = new JButton("Exit");

        add(createBtn);
        add(resetBtn);
        add(exitBtn);

        createBtn.addActionListener(e -> frame.getCanvas().randomizeWalls());
        resetBtn.addActionListener(e -> frame.getCanvas().resetGrid());
        exitBtn.addActionListener(e -> System.exit(0));
    }
}