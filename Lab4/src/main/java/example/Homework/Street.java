package example.Homework;
//Edge in graph
public class Street implements Comparable<Street>{
    private String name;
    private double length;
    private Intersection intersectionOne;
    private Intersection intersectionTwo;

    public Street (String name, double length, Intersection intersectionOne, Intersection intersectionTwo) {
        this.intersectionTwo = intersectionTwo;
        this.intersectionOne = intersectionOne;
        this.length = length;
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public double getLength() {
        return length;
    }
    public Intersection getIntersectionOne() {
        return intersectionOne;
    }
    public Intersection getIntersectionTwo() {
        return intersectionTwo;
    }
    @Override
    public String toString() {
        return "Street{" +
                "name='" + name + '\'' +
                ", length=" + length +
                ", intersectionOne=" + intersectionOne +
                ", intersectionTwo=" + intersectionTwo +
                '}';
    }
    @Override
    public int compareTo(Street o) {
        return Double.compare(this.length, o.length);
    }
}
