package homework;
//serializable: needed for save and load maze.ser file
import java.io.Serializable;
// Maze represents the entire maze structure, 
// which consists of a grid of MazeCell objects.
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