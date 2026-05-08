package example.Compulsory;

import java.util.Objects;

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
        if (this == o) return true;
        if (!(o instanceof Intersection)) return false;
        Intersection intersection = (Intersection) o;
        return Objects.equals(name, intersection.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public int compareTo(Intersection o) {
        return this.name.compareTo(o.name);
    }
}
