package example.Homework;
import java.util.*;

public class City {
    private Set<Intersection> intersections; //Set we want no duplicates, each intersection is unique
    private List<Street> streets; // List order streets matters, we can have more streets with same intersections, we can have duplicates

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
    //Adjacency list of the graph
    public Map<Intersection, List<Street>> buildAdjacency() { //Map for key-value, fast
        Map<Intersection, List<Street>> map = new HashMap<>(); //Hashmap implementation of Map
        //initialize map: for each intersection, create an empty list of streets
        for (Intersection i : intersections) map.put(i, new ArrayList<>()); //ArrayList implementation of List, fast
        //iteration through streets
        for (Street s : streets) {
            //for each street we add intersections and create the list of streets
            map.get(s.getIntersectionOne()).add(s);
            map.get(s.getIntersectionTwo()).add(s);
        }
        return map;
    }
    @Override
    public String toString() {
        return "City{" +
                "intersections=" + intersections +
                ", streets=" + streets +
                '}';
    }
}