package compulsory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bunny implements Runnable {

    private final Maze maze;
    private final GameController controller;

    private int row;
    private int col;

    private final Random rand = new Random();

    public Bunny(Maze maze, GameController controller) {

        this.maze = maze;
        this.controller = controller;

        MazeCell start = maze.getRandomCell();

        row = start.row;
        col = start.col;

        start.occupant = "B";
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public void run() {

        while (!controller.isGameOver()) {

            moveRandom();

            if (row == maze.exitRow && col == maze.exitCol) {

                controller.endGame("Bunny escaped!");
                return;
            }

            controller.printState();

            sleep();
        }
    }

    private void moveRandom() {

        List<int[]> possible = new ArrayList<>();

        int[][] dirs = {
                {-1, 0},
                {0, 1},
                {1, 0},
                {0, -1}
        };

        for (int[] d : dirs) {

            int nr = row + d[0];
            int nc = col + d[1];

            if (!maze.canMove(row, col, nr, nc))
                continue;

            MazeCell next = maze.grid[nr][nc];

            synchronized (next) {

                if (!next.occupied) {
                    possible.add(new int[]{nr, nc});
                }
            }
        }

        if (possible.isEmpty())
            return;

        int[] chosen = possible.get(rand.nextInt(possible.size()));

        MazeCell current = maze.grid[row][col];
        MazeCell next = maze.grid[chosen[0]][chosen[1]];

        synchronized (current) {
            current.leave();
        }

        synchronized (next) {

            next.enter("B");

            row = chosen[0];
            col = chosen[1];
        }
    }

    private void sleep() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {
        }
    }
}