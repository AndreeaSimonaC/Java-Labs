package homework;
//clasa pentru a stoca informatii despre pozitia iepurelui, folosita pentru a impartasi informatii intre thread-uri
// robotii pot folosi aceasta clasa pentru a afla pozitia iepurelui daca il vad, si pentru a se orienta in maze

public class SharedMemory {

    private int bunnyRow = -1;
    private int bunnyCol = -1;

    private boolean bunnySeen = false;

    public synchronized void updateBunnyPosition(int row, int col) {
        bunnyRow = row;
        bunnyCol = col;
        bunnySeen = true;
    }
    public synchronized int getBunnyRow() { return bunnyRow; }
    public synchronized int getBunnyCol() { return bunnyCol; }
    public synchronized boolean hasBunnyInfo() { return bunnySeen; }
}