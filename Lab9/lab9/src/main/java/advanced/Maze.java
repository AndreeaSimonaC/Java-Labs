package advanced;

import java.io.Serializable;
import java.util.Random;
//clasa pentru reprezentarea maze-ului, contine grid de MazeCell, dimensiuni maze-ului, pozitia iesirii
public class Maze implements Serializable {

    public int rows;
    public int cols;
    public MazeCell[][] grid;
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
        exitRow = rows - 1;
        exitCol = cols - 1;
    }

    public boolean isValidCell(int row, int col) { return row >= 0 && col >= 0 && row < rows && col < cols; }

    public boolean canMove(int row, int col, int newRow, int newCol) {

        if (!isValidCell(newRow, newCol)) return false;
        MazeCell current = grid[row][col];
        if (newRow == row - 1 && newCol == col) return !current.top;
        if (newRow == row && newCol == col + 1) return !current.right;
        if (newRow == row + 1 && newCol == col) return !current.bottom;
        if (newRow == row && newCol == col - 1) return !current.left;
        return false;
    }

    public MazeCell getRandomFreeCell() {
        Random rand = new Random();
        while (true) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            MazeCell cell = grid[r][c];
            synchronized (cell) {
                if (!cell.isOccupied()) {
                    cell.enter(".");
                    return cell;
                }
            }
        }
    }
    public void generateOpenMaze() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                MazeCell c = grid[i][j];
                c.top = false;
                c.right = false;
                c.bottom = false;
                c.left = false;
            }
        }
    }
}