package advanced;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
//changed
public class DrawingPanel extends JPanel {

    private Maze maze;
    private final int cellSize = 25;

    private boolean generating = false;
    private int delay = 20; // ms (controlled by slider)

    public DrawingPanel() { setPreferredSize(new Dimension(800, 800)); }

    public void setDelay(int d) { this.delay = d; }

    public Maze getMaze() { return maze; }

    public void createMaze(int rows, int cols) {
        maze = new Maze(rows, cols);
        repaint();
    }

    public void resetMaze() {
        if (maze == null) return;
        for (var row : maze.grid)
            for (var c : row) {
                c.top = c.right = c.bottom = c.left = true;
                c.visited = false;
            }
        repaint();
    }

    public void generateDFSAnimated() {
        if (maze == null || generating) return;

        generating = true;

        new Thread(() -> {
            Stack<MazeCell> stack = new Stack<>();
            MazeCell start = maze.grid[0][0];
            start.visited = true;
            stack.push(start);

            Random rand = new Random();

            while (!stack.isEmpty()) {
                MazeCell current = stack.peek();

                List<MazeCell> neighbors = getUnvisitedNeighbors(current);

                if (!neighbors.isEmpty()) {
                    MazeCell next = neighbors.get(rand.nextInt(neighbors.size()));
                    removeWall(current, next);
                    next.visited = true;
                    stack.push(next);
                } else {  stack.pop(); }
                repaintSafe();
                sleep();
            }
            generating = false;
        }).start();
    }

    private void repaintSafe() { SwingUtilities.invokeLater(this::repaint); }

    private void sleep() { try { Thread.sleep(delay); } catch (InterruptedException ignored) {} }

    private List<MazeCell> getUnvisitedNeighbors(MazeCell c) {
        List<MazeCell> list = new ArrayList<>();
        int r = c.row, col = c.col;

        if (r > 0 && !maze.grid[r-1][col].visited) list.add(maze.grid[r-1][col]);
        if (col < maze.cols-1 && !maze.grid[r][col+1].visited) list.add(maze.grid[r][col+1]);
        if (r < maze.rows-1 && !maze.grid[r+1][col].visited) list.add(maze.grid[r+1][col]);
        if (col > 0 && !maze.grid[r][col-1].visited) list.add(maze.grid[r][col-1]);

        return list;
    }

    private void removeWall(MazeCell a, MazeCell b) {
        if (a.row == b.row) {
            if (a.col < b.col) { a.right = false; b.left = false; }
            else { a.left = false; b.right = false; }
        } else {
            if (a.row < b.row) { a.bottom = false; b.top = false; }
            else { a.top = false; b.bottom = false; }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (maze == null) return;

        Graphics2D g2 = (Graphics2D) g;

        for (int i = 0; i < maze.rows; i++) {
            for (int j = 0; j < maze.cols; j++) {
                int x = j * cellSize;
                int y = i * cellSize;

                MazeCell c = maze.grid[i][j];

                // color visited cells (nice animation effect)
                if (c.visited) {
                    g2.setColor(new Color(200, 230, 255));
                    g2.fillRect(x, y, cellSize, cellSize);
                }

                g2.setColor(Color.BLACK);

                if (c.top) g2.drawLine(x, y, x + cellSize, y);
                if (c.right) g2.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
                if (c.bottom) g2.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                if (c.left) g2.drawLine(x, y, x, y + cellSize);
            }
        }
    }
}