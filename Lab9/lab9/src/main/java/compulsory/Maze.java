package compulsory;

import java.io.Serializable;
import java.util.Random;

public class Maze implements Serializable {

    public int rows;
    public int cols;

    public MazeCell[][] grid;

    // exit position
    public final int exitRow;
    public final int exitCol;

    public Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        grid = new MazeCell[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = new MazeCell(i, j);
            }
        }

        // exit = bottom-right
        exitRow = rows - 1;
        exitCol = cols - 1;
    }

    // check bounds
    public boolean isValidCell(int row, int col) {
        return row >= 0 &&
               col >= 0 &&
               row < rows &&
               col < cols;
    }

    // returns true if movement between cells is possible
    public boolean canMove(int row, int col, int newRow, int newCol) {

        if (!isValidCell(newRow, newCol))
            return false;

        MazeCell current = grid[row][col];

        // UP
        if (newRow == row - 1 && newCol == col)
            return !current.top;

        // RIGHT
        if (newRow == row && newCol == col + 1)
            return !current.right;

        // DOWN
        if (newRow == row + 1 && newCol == col)
            return !current.bottom;

        // LEFT
        if (newRow == row && newCol == col - 1)
            return !current.left;

        return false;
    }

    // get random free cell
    public MazeCell getRandomCell() {
        Random rand = new Random();

        while (true) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);

            MazeCell cell = grid[r][c];

            synchronized (cell) {
                if (!cell.occupied) {
                    cell.occupied = true;
                    return cell;
                }
            }
        }
    }
}