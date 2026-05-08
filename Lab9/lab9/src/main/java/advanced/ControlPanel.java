package advanced;

import javax.swing.*;
//la fel
public class ControlPanel extends JPanel {

    public ControlPanel(GameController controller) {

        JButton start = new JButton("Start");
        JButton exit = new JButton("Exit");

        add(start);
        add(exit);

        start.addActionListener(e -> controller.startGame());
        exit.addActionListener(e -> System.exit(0));
    }
}