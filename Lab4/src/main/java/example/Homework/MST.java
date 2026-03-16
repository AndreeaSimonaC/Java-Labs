package example.Homework;

import java.util.List;
//Solution of MST problem
public class MST {
    //List of streets in MST, cost is total cost of MST streets
    private List<Street> streets;
    private double cost;

    public MST(List<Street> streets, double cost) {
        this.streets = streets;
        this.cost = cost;
    }
    public double getCost() {
        return cost;
    }
    public List<Street> getStreets() {
        return streets;
    }
    @Override
    public String toString() {
        return "Cost=" + cost + " streets=" + streets;
    }
}