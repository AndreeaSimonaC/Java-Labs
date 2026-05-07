package advanced;

import java.io.Serializable;
//changed
public class MazeCell implements Serializable {
    public int row, col;
    public boolean top = true;
    public boolean right = true;
    public boolean bottom = true;
    public boolean left = true;
    public boolean visited = false;

    public MazeCell(int row, int col) {
        this.row = row;
        this.col = col;
    }
}