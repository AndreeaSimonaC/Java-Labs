package advanced;

import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
//fata de homework: am eliminat functionalitatea de editare manuala a peretilor, export ca img, si bsf validation,
public class DrawingPanel extends JPanel {
        private final GameController controller;
        private final Maze maze;
        private BufferedImage bunnyImage;
        private BufferedImage robotImage;
        private final int cellSize = 50;

        public DrawingPanel(GameController controller) {
                this.controller = controller;
                this.maze = controller.getMaze();
                setPreferredSize(new Dimension(maze.cols * cellSize, maze.rows * cellSize));
                try {
                        bunnyImage = ImageIO.read(getClass().getResource("/bunny.png"));
                        robotImage = ImageIO.read(getClass().getResource("/robot.png"));
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }

        @Override
        protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                for (int i = 0; i < maze.rows; i++) {
                        for (int j = 0; j < maze.cols; j++) {

                                MazeCell cell = maze.grid[i][j];

                                int x = j * cellSize;
                                int y = i * cellSize;

                                g2.setColor(Color.WHITE);
                                g2.fillRect(x, y, cellSize, cellSize);

                                if (i == maze.exitRow && j == maze.exitCol) {
                                        g2.setColor(Color.GREEN);
                                        g2.fillRect(x, y, cellSize, cellSize);
                                }

                                if (cell.getOccupant().equals("B")) {
                                        g2.setColor(Color.PINK);
                                        g2.drawImage(bunnyImage, x + 5, y + 5, 40, 40, null);
                                }

                                else if (cell.getOccupant().equals("R")) {
                                        g2.setColor(Color.RED);
                                        g2.drawImage(robotImage, x + 5, y + 5, 40, 40, null);
                                }
                                g2.setColor(Color.BLACK);
                                if (cell.top) g2.drawLine(x, y,  x + cellSize, y);
                                if (cell.right) g2.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
                                if (cell.bottom) g2.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                                if (cell.left)  g2.drawLine(x, y, x, y + cellSize);
                        }
                }
        }
}