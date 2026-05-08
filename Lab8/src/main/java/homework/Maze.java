package homework;

import java.io.Serializable;
//clasa pt reprezentarea maze-ului, contine grid de MazeCell, dimensiuni maze-ului
//serializable pt save/load maze state
public class Maze implements Serializable {
    public int rows, cols;
    public MazeCell[][] grid;
    public Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new MazeCell[rows][cols];
        //initializing every cell
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                grid[i][j] = new MazeCell(i, j);
    }
}