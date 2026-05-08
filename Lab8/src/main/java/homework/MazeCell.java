package homework;

//reprezinta o celula din maze, stocheaza pozitia si peretii prezenti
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
