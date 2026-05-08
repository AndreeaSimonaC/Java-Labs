package homework;

import java.io.Serializable;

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
    //metoda pentru a verifica daca celula este ocupata, cine o ocupa, si daca e ocupata de iepure
    public synchronized boolean isOccupied() { return occupied; }
    //metoda pentru a afla cine ocupa celula, daca e ocupata
    public synchronized String getOccupant() { return occupant; }
    //metoda pentru a verifica daca celula e ocupata de iepure, folosita pentru a determina daca robotul a prins iepurele
    public synchronized boolean hasBunny() { return occupant.equals("B");}
    @Override
    //metoda toString pentru a afisa celula in consola, folosita pentru debugging
    //  si pentru a afisa starea maze-ului in manager thread la intervale regulate
    public synchronized String toString() { return occupant; }
}