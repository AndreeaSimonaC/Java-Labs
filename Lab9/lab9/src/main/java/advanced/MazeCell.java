package advanced;

import java.io.Serializable;
//la fel
public class MazeCell implements Serializable {

    public int row;
    public int col;
    public boolean top = true;
    public boolean right = true;
    public boolean bottom = true;
    public boolean left = true;
    public boolean visited = false;
    public boolean exploredByRobot = false;
    private boolean occupied = false;
    private String occupant = ".";

    public MazeCell(int row, int col) {
        this.row = row;
        this.col = col;
    }
    public synchronized boolean enter(String entity) {
        if (occupied && !occupant.equals("B")) {  return false; }
        occupied = true;
        occupant = entity;
        return true;
    }

    public synchronized void leave() {
        occupied = false;
        occupant = ".";
    }

    public synchronized boolean isOccupied() { return occupied; }
    public synchronized String getOccupant() { return occupant; }
    public synchronized boolean hasBunny() { return occupant.equals("B"); }

    @Override
    public synchronized String toString() { return occupant; }
}