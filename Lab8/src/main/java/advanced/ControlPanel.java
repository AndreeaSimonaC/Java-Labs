package advanced;

import javax.swing.*;
//diferente fata de versiunea homework:
//1. am adaugat un slider pt controlul vitezei animatiei de generare a maze-ului
//2. am inlocuit butonul de generare random cu unul care genereaza maze folosind algoritmul DFS, animat
//3. am eliminat butoanele de check, save, load, export, exit pentru a simplifica interfata si a ne concentra pe generare si reset
//4. am redenumit butonul de generare din "Create" in "Generate (DFS)" pentru a reflecta noua functionalitate
//5. am redenumit butonul de export in "Init Grid" pentru a reflecta faptul ca acum initializeaza grid-ul cu dimensiunile date de user, in loc sa exporte imaginea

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