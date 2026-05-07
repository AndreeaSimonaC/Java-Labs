package compulsory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Robot implements Runnable {

    private final int id;

    private final Maze maze;
    private final Bunny bunny;
    private final SharedMemory memory;
    private final GameController controller;

    private int row;
    private int col;

    private final Random rand = new Random();

    public Robot(int id,
                 Maze maze,
                 Bunny bunny,
                 SharedMemory memory,
                 GameController controller) {

        this.id = id;
        this.maze = maze;
        this.bunny = bunny;
        this.memory = memory;
        this.controller = controller;

        MazeCell start = maze.getRandomCell();

        row = start.row;
        col = start.col;

        start.occupant = "R";
    }

    @Override
    public void run() {

        while (!controller.isGameOver()) {

            detectBunny();

            moveRandom();

            if (row == bunny.getRow() &&
                col == bunny.getCol()) {

                controller.endGame("Robot " + id + " caught the bunny!");
                return;
            }

            controller.printState();

            sleep();
        }
    }

    private void detectBunny() {

        int dist =
                Math.abs(row - bunny.getRow()) +
                Math.abs(col - bunny.getCol());

        if (dist <= 1) {
            memory.updateBunnyPosition(
                    bunny.getRow(),
                    bunny.getCol()
            );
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

            // robot can enter:
            // - free cells
            // - bunny cell
            if (!next.occupied ||
                    next.occupant.equals("B")) {

                possible.add(new int[]{nr, nc});
            }
        }
    }

    if (possible.isEmpty())
        return;

    int[] chosen =
            possible.get(rand.nextInt(possible.size()));

    MazeCell current =
            maze.grid[row][col];

    MazeCell next =
            maze.grid[chosen[0]][chosen[1]];

    boolean bunnyCaught = false;

    synchronized (next) {

        // check BEFORE overwriting occupant
        if (next.occupant.equals("B")) {
            bunnyCaught = true;
        }

        synchronized (current) {
            current.leave();
        }

        next.enter("R");

        row = chosen[0];
        col = chosen[1];
    }

    if (bunnyCaught) {
        controller.endGame(
                "Robot " + id + " caught the bunny!"
        );
    }
}

    private void sleep() {
        try {
            Thread.sleep(400);
        } catch (InterruptedException ignored) {
        }
    }
}