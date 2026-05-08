package advanced;
//clasa pentru memorie partajata intre roboti, 
// pentru a stoca pozitia iepurelui cand este detectat de vreun robot, 
// si pentru a oferi informatii proaspete despre pozitia iepurelui catre ceilalti roboti
public class SharedMemory {

    private int bunnyRow = -1;
    private int bunnyCol = -1;
    private boolean bunnySeen = false;
    private long lastSeenTime = 0;
    public synchronized void updateBunnyPosition(int row, int col) {
        bunnyRow = row;
        bunnyCol = col;
        bunnySeen = true;
        lastSeenTime = System.currentTimeMillis();
    }

    public synchronized int getBunnyRow() { return bunnyRow; }
    public synchronized int getBunnyCol() { return bunnyCol; }
    public synchronized boolean hasFreshInfo() { return bunnySeen && (System.currentTimeMillis() - lastSeenTime) < 5000; }
    public synchronized void clearInfo() { bunnySeen = false; }
}