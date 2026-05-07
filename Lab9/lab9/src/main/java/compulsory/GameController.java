package compulsory;

import java.util.ArrayList;
import java.util.List;

public class GameController {

    private final Maze maze;

    private final Bunny bunny;

    private final SharedMemory memory;

    private final List<Robot> robots = new ArrayList<>();

    private volatile boolean gameOver = false;

    public GameController(int rows, int cols, int robotCount) {

        maze = new Maze(rows, cols);

        generateOpenMaze();

        memory = new SharedMemory();

        bunny = new Bunny(maze, this);

        for (int i = 0; i < robotCount; i++) {

            robots.add(
                    new Robot(
                            i + 1,
                            maze,
                            bunny,
                            memory,
                            this
                    )
            );
        }
    }

    // simple open maze
    private void generateOpenMaze() {

        for (int i = 0; i < maze.rows; i++) {
            for (int j = 0; j < maze.cols; j++) {

                MazeCell c = maze.grid[i][j];

                c.top = false;
                c.right = false;
                c.bottom = false;
                c.left = false;
            }
        }
    }

    public synchronized void endGame(String msg) {

        if (gameOver)
            return;

        gameOver = true;

        System.out.println();
        System.out.println("GAME OVER");
        System.out.println(msg);
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public synchronized void printState() {
        TextRenderer.printMaze(maze);
    }

    public void startGame() {

        new Thread(bunny).start();

        for (Robot r : robots) {
            new Thread(r).start();
        }
    }
}
