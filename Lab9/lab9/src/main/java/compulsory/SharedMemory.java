package compulsory;

public class SharedMemory {

    private int bunnyRow = -1;
    private int bunnyCol = -1;

    private boolean bunnySeen = false;

    public synchronized void updateBunnyPosition(int row, int col) {
        bunnyRow = row;
        bunnyCol = col;
        bunnySeen = true;
    }

    public synchronized int getBunnyRow() {
        return bunnyRow;
    }

    public synchronized int getBunnyCol() {
        return bunnyCol;
    }

    public synchronized boolean hasBunnyInfo() {
        return bunnySeen;
    }
}