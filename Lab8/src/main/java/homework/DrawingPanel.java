package homework;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
//clasa pt desenare mare, editare pereti, bsf validation, random maze generation, export ca img
public class DrawingPanel extends JPanel {
    private Maze maze;
    private final int cellSize = 40;
    private final Random rand = new Random();

    public DrawingPanel() {
        setPreferredSize(new Dimension(600, 600));
        addMouseListener(new MouseAdapter() { public void mouseClicked(MouseEvent e) { toggleWall(e.getX(), e.getY());} }); }
    public void createMaze(int rows, int cols) {
        maze = new Maze(rows, cols);
        repaint();
    }
    public Maze getMaze() {return maze;}
    public void setMaze(Maze m) {
        this.maze = m;
        repaint();
    }
    public void resetMaze() {
        if (maze == null) return;
        for (var row : maze.grid) for (var c : row) c.top = c.right = c.bottom = c.left = true;
        repaint();
    }
    public void randomize() {
        if (maze == null) return;
        for (int i = 0; i < maze.rows; i++) {
            for (int j = 0; j < maze.cols; j++) {
                MazeCell c = maze.grid[i][j];
                if (rand.nextBoolean() && j < maze.cols - 1) {
                    c.right = false;
                    maze.grid[i][j + 1].left = false;
                }
                if (rand.nextBoolean() && i < maze.rows - 1) {
                    c.bottom = false;
                    maze.grid[i + 1][j].top = false;
                }
            }
        }
        repaint();
    }
    private void toggleWall(int x, int y) {
        if (maze == null) return;
        int col = x / cellSize;
        int row = y / cellSize;
        if (row >= maze.rows || col >= maze.cols) return;
        MazeCell c = maze.grid[row][col];
        int dx = x % cellSize;
        int dy = y % cellSize;
        int margin = 8;
        if (dy < margin) c.top = !c.top;
        else if (dx > cellSize - margin) c.right = !c.right;
        else if (dy > cellSize - margin) c.bottom = !c.bottom;
        else if (dx < margin) c.left = !c.left;

        repaint();
    }
    //bfs pentru validare traversare
    //vizitam fiecare celula, daca ajungem la destinatie return true, altfel continuam pana epuizam coada
    public boolean isTraversable() {
        if (maze == null) return false;
        boolean[][] visited = new boolean[maze.rows][maze.cols];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0});
        visited[0][0] = true;
        int[][] dirs = {{-1,0},{0,1},{1,0},{0,-1}};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1];

            if (r == maze.rows - 1 && c == maze.cols - 1) return true;

            MazeCell cell = maze.grid[r][c];

            for (int i = 0; i < 4; i++) {
                int nr = r + dirs[i][0];
                int nc = c + dirs[i][1];

                if (nr < 0 || nc < 0 || nr >= maze.rows || nc >= maze.cols) continue;
                if (visited[nr][nc]) continue;

                boolean canMove = (i == 0 && !cell.top) || (i == 1 && !cell.right) || (i == 2 && !cell.bottom) || (i == 3 && !cell.left);

                if (canMove) {
                    visited[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                }
            }
        }
        return false;
    }

    public void exportImage() {
        BufferedImage img = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = img.createGraphics();
        paint(g2);
        try {ImageIO.write(img, "png", new File("maze.png"));
        } catch (Exception e) {e.printStackTrace();}
    }
    //paintComponent deseneaza fiecare celula a maze-ului, 
    //folosind linii pentru a reprezenta peretii. 
    //Se itereaza prin fiecare celula si se verifica daca peretii sunt prezenti pentru a decide ce linii sa deseneze.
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

                g2.setColor(Color.LIGHT_GRAY);
                g2.fillRect(x, y, cellSize, cellSize);

                g2.setColor(Color.BLACK);

                if (c.top) g2.drawLine(x, y, x + cellSize, y);
                if (c.right) g2.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
                if (c.bottom) g2.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                if (c.left) g2.drawLine(x, y, x, y + cellSize);
            }
        }
    }
}