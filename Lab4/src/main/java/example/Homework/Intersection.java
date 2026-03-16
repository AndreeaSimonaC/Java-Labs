package example.Homework;

import java.util.Objects;
// Vertex in graph
// Comparable: to be able to sort the intersections
public class Intersection implements Comparable<Intersection> {
    private String name;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Intersection(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Intersection{" +
                "name='" + name + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //if objects are the same in memory
        if (!(o instanceof Intersection)) return false; //if object to be comparared is not type Intersecion
        Intersection intersection = (Intersection) o; //Cast to convert Object in Intersection type
        return Objects.equals(name, intersection.name); //Compare name of intersections=>true
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(name);//numerical code of object (needed for HashSet, HashMap)
    }
    //CompareTo: defines natural order
    @Override
    public int compareTo(Intersection o) {
        return this.name.compareTo(o.name);
    }
}
