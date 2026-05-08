package homework;

import javax.swing.*;
//panoul de control pentru joc, 
// contine butoane pentru start si exit, 
// trimite comenzi catre GameController pentru a porni jocul sau a iesi din aplicatie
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