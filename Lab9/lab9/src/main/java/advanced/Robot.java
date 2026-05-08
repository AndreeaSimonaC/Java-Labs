package advanced;

import java.util.*;
//diferenta fata de homework: am adaugat mecanism de detectare a iepurelui in apropiere,
//  si un mecanism de memorie partajata intre roboti pentru a stoca pozitia iepurelui cand este detectat
//clasa care reprezinta un robot, ruleaza intr-un thread separat, 
// se misca prin maze pentru a prinde iepurele, 
// folosind atat detectia directa cat si informatiile partajate de ceilalti roboti
//robotul incearca sa se miste catre iepure daca are informatii proaspete despre pozitia acestuia, 
// altfel se misca "inteligent" explorand celulele nevizitate sau mai putin vizitate pentru a gasi iepurele
//fiecare robot are o viteza care poate fi controlata din interfata, si poate fi pus pe pauza sau reluat
//toate miscarile si detectiile sunt sincronizate pentru a evita probleme de concurenta,
//  iar robotii actualizeaza GUI-ul dupa fiecare miscare pentru a reflecta noua pozitie
//daca un robot prinde iepurele, jocul se termina si se afiseaza un mesaj corespunzator
public class Robot implements Runnable {

    private final int id;
    private final Maze maze;
    private final Bunny bunny;
    private final SharedMemory memory;
    private final GameController controller;
    private int row;
    private int col;
    private final Random rand = new Random();
    private volatile int speed = 400;
    private volatile boolean paused = false;

    public Robot(int id, Maze maze, Bunny bunny, SharedMemory memory, GameController controller) {
        this.id = id;
        this.maze = maze;
        this.bunny = bunny;
        this.memory = memory;
        this.controller = controller;
        MazeCell start = maze.getRandomFreeCell();
        while (start.row == maze.exitRow && start.col == maze.exitCol) { start = maze.getRandomFreeCell(); }
        row = start.row;
        col = start.col;
        start.enter("R");
    }
    public void setSpeed(int speed) { this.speed = speed; }
    public void pauseEntity() { paused = true; }
    public void resumeEntity() { paused = false; }

    @Override
    public void run() {
        while (!controller.isGameOver()) {
            detectBunny();
            if (memory.hasFreshInfo()) { moveTowardBunny(); } else { moveSmart(); }
            if (row == bunny.getRow() && col == bunny.getCol()) {
                controller.endGame("Robot " + id + " caught the bunny!");
                return;
            }
            sleep();
        }
    }

    private void detectBunny() {
        int distance = Math.abs(row - bunny.getRow()) + Math.abs(col - bunny.getCol());
        if (distance <= 2) { memory.updateBunnyPosition(bunny.getRow(), bunny.getCol()); }
    }

    private void moveSmart() {
        List<int[]> unexplored = new ArrayList<>();
        List<int[]> explored = new ArrayList<>();
        int[][] dirs = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };

        for (int[] d : dirs) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (!maze.canMove(row, col, nr, nc)) continue;

            MazeCell next = maze.grid[nr][nc];
            synchronized (next) {
                if (!next.isOccupied() || next.hasBunny()) {
                    if (!next.exploredByRobot) { unexplored.add(new int[] { nr, nc });
                    } else { explored.add(new int[] { nr, nc }); }
                }
            }
        }

        List<int[]> possible = !unexplored.isEmpty() ? unexplored : explored;

        if (possible.isEmpty()) return;
        int[] chosen = possible.get(rand.nextInt(possible.size()));
        moveTo(chosen[0], chosen[1]);
    }

    private void moveTowardBunny() {
        int targetRow = memory.getBunnyRow();
        int targetCol = memory.getBunnyCol();
        int bestRow = row;
        int bestCol = col;
        int bestDistance = Integer.MAX_VALUE;

        int[][] dirs = {{ -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };

        for (int[] d : dirs) {
            int nr = row + d[0];
            int nc = col + d[1];
            if (!maze.canMove(row, col, nr, nc)) continue;

            MazeCell next = maze.grid[nr][nc];

            synchronized (next) {
                if (!next.isOccupied() || next.hasBunny()) {
                    int dist = Math.abs(nr - targetRow) + Math.abs(nc - targetCol);
                    if (dist < bestDistance) {
                        bestDistance = dist;
                        bestRow = nr;
                        bestCol = nc;
                    }
                }
            }
        }
        if (bestRow == row && bestCol == col) return;
        moveTo(bestRow, bestCol);
    }

    private void moveTo(int newRow, int newCol) {

        MazeCell current = maze.grid[row][col];
        MazeCell next = maze.grid[newRow][newCol];
        boolean bunnyCaught = false;
        synchronized (next) {

            if (next.hasBunny()) { bunnyCaught = true; }
            synchronized (current) { current.leave(); }
            next.enter("R");
            next.exploredByRobot = true;
            row = newRow;
            col = newCol;
        }
        controller.refreshGUI();
        if (bunnyCaught) { controller.endGame("Robot " + id  + " caught the bunny!"); }
    }
    private void sleep() {
        while (paused && !controller.isGameOver()) { try { Thread.sleep(100); } catch (InterruptedException ignored) { } }
        try { Thread.sleep(speed); } catch (InterruptedException ignored) { }
    }
}