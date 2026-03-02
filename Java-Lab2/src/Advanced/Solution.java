package Advanced;
import Homework.*;

import java.util.List;

public class Solution {

    private Location[] path;
    private int pathLength;
    private double totalCost;

    public Solution(Location[] path, int pathLength, double totalCost) {
        this.path = path;
        this.pathLength = pathLength;
        this.totalCost = totalCost;
    }
    public void printSolution() {
        System.out.println("Route: ");
        for(int i = 0; i <pathLength; i++) {
            System.out.println(path[i].getName());
            if(i<pathLength-1) {
                System.out.println(" to ");
            }
        }
        System.out.println(" total cost: " + totalCost + "\n");
    }
}
