package compulsory;
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class DrawingPanel extends JPanel {
    private int rows = 10, cols = 10;
    private int cellSize = 40;
    private MazeCell[][] grid;
    private final Random rand = new Random();

    public DrawingPanel() {
        setPreferredSize(new Dimension(400, 400));
    }

    public void createGrid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new MazeCell[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = new MazeCell(i, j);
            }
        }
        repaint();
    }

    public void resetGrid() {
        if (grid == null) return;
        for (MazeCell[] row : grid) {
            for (MazeCell cell : row) {
                cell.top = cell.right = cell.bottom = cell.left = true;
            }
        }
        repaint();
    }

    public void randomizeWalls() {
        if (grid == null) return;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                MazeCell cell = grid[i][j];

                if (rand.nextBoolean() && j < cols - 1) {
                    cell.right = false;
                    grid[i][j + 1].left = false;
                }
                if (rand.nextBoolean() && i < rows - 1) {
                    cell.bottom = false;
                    grid[i + 1][j].top = false;
                }
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (grid == null) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = j * cellSize;
                int y = i * cellSize;

                MazeCell cell = grid[i][j];

                if (cell.top)
                    g2.drawLine(x, y, x + cellSize, y);
                if (cell.right)
                    g2.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
                if (cell.bottom)
                    g2.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                if (cell.left)
                    g2.drawLine(x, y, x, y + cellSize);
            }
        }
    }
}