package homework;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;
//clasa care controleaza logica jocului, 
// tine evidenta starii maze-ului, 
// pozitia iepurelui si a robotilor, 
// verifica conditiile de victorie/infrangere, 
// gestioneaza concurenta intre thread-uri
public class GameController {

    private final Maze maze;

    private final Bunny bunny;
    private DrawingPanel panel;
    private final SharedMemory memory;

    private final List<Robot> robots = new ArrayList<>();

    private volatile boolean gameOver = false;

    public GameController(int rows, int cols, int robotCount) {

        maze = new Maze(rows, cols);
        maze.generateOpenMaze();
        memory = new SharedMemory();
        bunny = new Bunny(maze, this);
        for (int i = 0; i < robotCount; i++) { robots.add(new Robot(i + 1, maze, bunny, memory,this)); }
    }

    public void setDrawingPanel(DrawingPanel panel) { this.panel = panel; }
    public Maze getMaze() { return maze; }
    public void refreshGUI() { if (panel != null) { SwingUtilities.invokeLater(panel::repaint);} }

    public synchronized void endGame(String message) {
        if (gameOver) return;
        gameOver = true;
        System.out.println();
        System.out.println("GAME OVER");
        System.out.println(message);
    }

    public boolean isGameOver() { return gameOver; }

    public synchronized void printState() { TextRenderer.printMaze(maze); }
    //metoda care porneste jocul, 
    // porneste thread-urile pentru iepure, roboti, manager si command listener
    public void startGame() {
        new Thread(bunny).start();
        for (Robot r : robots) { new Thread(r).start(); }

        Thread manager = new Thread(new ManagerThread( this, 60));
        manager.setDaemon(true);
        manager.start();

        new Thread(new CommandListener(bunny, robots, this)).start();
    }
}