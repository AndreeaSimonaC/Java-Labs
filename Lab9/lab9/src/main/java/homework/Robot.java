package homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
//clasa care reprezinta un robot in joc, ruleaza intr-un thread separat,
// are o pozitie curenta in maze, poate detecta iepurele daca e in apropiere,
// se misca inteligent spre celule neexplorate sau celule explorate daca nu are optiuni,
// si incearca sa prinda iepurele pentru a castiga jocul

public class Robot implements Runnable {

    private final int id;

    private final Maze maze;
    private final Bunny bunny;
    private final SharedMemory memory;
    private final GameController controller;
    private int row;
    private int col;
    private final Random rand = new Random();
    private volatile int speed = 400;
    private volatile boolean paused = false;
    public Robot(int id, Maze maze, Bunny bunny, SharedMemory memory, GameController controller) {
        this.id = id;
        this.maze = maze;
        this.bunny = bunny;
        this.memory = memory;
        this.controller = controller;
        MazeCell start = maze.getRandomFreeCell();
        row = start.row;
        col = start.col;
        start.enter("R");
    }

    public void setSpeed(int speed) { this.speed = speed; }
    public void pauseEntity() { paused = true;}
    public void resumeEntity() { paused = false; }

    @Override
    public void run() {
        while (!controller.isGameOver()) {
            detectBunny();
            moveSmart();
            if (row == bunny.getRow() && col == bunny.getCol()) {
                controller.endGame("Robot " + id + " caught the bunny!");
                return;
            }
            sleep();
        }
    }

    private void detectBunny() {
        int distance =Math.abs(row - bunny.getRow()) + Math.abs(col - bunny.getCol());
        if (distance <= 1) {  memory.updateBunnyPosition(bunny.getRow(), bunny.getCol()); }
    }
    private void moveSmart() {
        List<int[]> unexplored = new ArrayList<>();
        List<int[]> explored = new ArrayList<>();
        int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1} };

        for (int[] d : dirs) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (!maze.canMove(row, col, nr, nc)) continue;

            MazeCell next = maze.grid[nr][nc];

            synchronized (next) {
                if (!next.isOccupied() || next.hasBunny()) {
                    if (!next.exploredByRobot) unexplored.add(new int[]{nr, nc});
                    else explored.add(new int[]{nr, nc});
                }
            }
        }

        List<int[]> possible = !unexplored.isEmpty() ? unexplored : explored;

        if (possible.isEmpty()) return;

        int[] chosen =possible.get(rand.nextInt(possible.size()));

        MazeCell current = maze.grid[row][col];
        MazeCell next = maze.grid[chosen[0]][chosen[1]];

        boolean bunnyCaught = false;
        synchronized (next) {
            if (next.hasBunny()) { bunnyCaught = true; }
            synchronized (current) { current.leave(); }
            next.enter("R");
            next.exploredByRobot = true;
            row = chosen[0];
            col = chosen[1];
            controller.refreshGUI();
        }

        if (bunnyCaught) { controller.endGame("Robot " + id + " caught the bunny!"); }
    }

    private void sleep() {
        while (paused && !controller.isGameOver()) { try { Thread.sleep(100); } catch (InterruptedException ignored) { }}
        try { Thread.sleep(speed); } catch (InterruptedException ignored) { }
    }
}