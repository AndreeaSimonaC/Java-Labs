package homework;

// MazeCell represents a single cell in the maze. 
// It contains information about its position (row and column) 
// and which walls are present (top, right, bottom, left). 
// The walls are represented as boolean values, 
// where true indicates the presence of a wall 
// and false indicates an open path.
public class MazeCell {
    public int row, col;
    public boolean top = true;
    public boolean right = true;
    public boolean bottom = true;
    public boolean left = true;
    public MazeCell(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
