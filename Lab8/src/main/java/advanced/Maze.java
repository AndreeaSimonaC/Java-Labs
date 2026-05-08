package advanced;

import java.io.Serializable;
//same cu homework, dar fara serializable pt ca nu avem save/load maze state in aceasta versiune, doar generare si reset
public class Maze implements Serializable {
    public int rows, cols;
    public MazeCell[][] grid;

    public Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new MazeCell[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                grid[i][j] = new MazeCell(i, j);
    }
}