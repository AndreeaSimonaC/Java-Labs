package compulsory;

import java.io.Serializable;

public class MazeCell implements Serializable {

    public int row;
    public int col;

    // walls
    public boolean top = true;
    public boolean right = true;
    public boolean bottom = true;
    public boolean left = true;

    // used by maze generator
    public boolean visited = false;

    // concurrency
    public boolean occupied = false;

    // optional: store who occupies the cell
    public String occupant = ".";

    public MazeCell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // synchronized enter
    public synchronized boolean enter(String entity) {

        if (occupied) {
            return false;
        }

        occupied = true;
        occupant = entity;

        return true;
    }

    // synchronized leave
    public synchronized void leave() {
        occupied = false;
        occupant = ".";
    }

    // check occupancy safely
    public synchronized boolean isOccupied() {
        return occupied;
    }

    @Override
    public String toString() {
        return occupant;
    }
}