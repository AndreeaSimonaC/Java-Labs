package homework;

public class TextRenderer {

    public static synchronized void printMaze(Maze maze) {

        System.out.println();

        for (int i = 0; i < maze.rows; i++) {
            for (int j = 0; j < maze.cols; j++) {
                MazeCell cell = maze.grid[i][j];
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}