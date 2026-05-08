package advanced;

import java.io.Serializable;
//changed fata de homework: am eliminat serializable pt ca nu avem save/load maze state in aceasta versiune, doar generare si reset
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