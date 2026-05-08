package example.Compulsory;

import java.util.List;
import java.util.Set;

public class City {

    private Set<Intersection> intersections;
    private List<Street> streets;

    public City(Set<Intersection> intersections, List<Street> streets) {
        this.intersections = intersections;
        this.streets = streets;
    }

    public Set<Intersection> getIntersections() {
        return intersections;
    }

    public List<Street> getStreets() {
        return streets;
    }

    @Override
    public String toString() {
        return "City{" +
                "intersections=" + intersections +
                ", streets=" + streets +
                '}';
    }
}