package homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
//clasa care reprezinta iepurele, se misca random prin maze, daca ajunge la iesire, castiga jocul
public class Bunny implements Runnable {

    private final Maze maze;
    private final GameController controller;
    private int row;
    private int col;
    private final Random rand = new Random();
    private volatile int speed = 300;
    private volatile boolean paused = false;

    public Bunny(Maze maze, GameController controller) {
        this.maze = maze;
        this.controller = controller;
        MazeCell start = maze.getRandomFreeCell();
        row = start.row;
        col = start.col;
        start.enter("B");
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void pauseEntity() { paused = true; }
    public void resumeEntity() { paused = false; }

    @Override
    public void run() {
        while (!controller.isGameOver()) {
            moveRandom();
            if (row == maze.exitRow && col == maze.exitCol) {
                controller.endGame("Bunny escaped!");
                return;
            }
            sleep();
        }
    }

    private void moveRandom() {
        List<int[]> possible = new ArrayList<>();
        int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        for (int[] d : dirs) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (!maze.canMove(row, col, nr, nc)) continue;

            MazeCell next = maze.grid[nr][nc];
            synchronized (next) { if (!next.isOccupied()) { possible.add(new int[]{nr, nc}); } }
        }
        if (possible.isEmpty()) return;

        int[] chosen = possible.get(rand.nextInt(possible.size()));

        MazeCell current = maze.grid[row][col];
        MazeCell next = maze.grid[chosen[0]][chosen[1]];
        //pentru a evita probleme de concurenta, sincronizam atat celula curenta cat si pe cea urmatoare
        synchronized (current) { current.leave();}
        synchronized (next) {
            next.enter("B");
            row = chosen[0];
            col = chosen[1];
            controller.refreshGUI();
        }
    }
    //metoda sleep care tine cont de pauza jocului, 
    // daca jocul e pus pe pauza, iepurele nu se misca, 
    // dar thread-ul nu e blocat, ci doar asteapta intr-un loop pana se reia jocul
    private void sleep() {
        while (paused && !controller.isGameOver()) { try { Thread.sleep(100); } catch (InterruptedException ignored) { } }
        try { Thread.sleep(speed);  } catch (InterruptedException ignored) { }
    }
}