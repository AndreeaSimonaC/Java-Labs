package Homework;
import java.util.Objects;

/**
 * This class is an abstract sealed class representing a general location (Airport, City or GasStation)
 * with a name and X and Y coordinates.
 */

public abstract sealed class Location permits Airport, City, GasStation {
    private String name;
    private double xCoord;
    private double yCoord;

    /**
     * Constructor for Location
     * @param name: name of the location
     * @param xCoord: x coordinate of the location
     * @param yCoord: y coordinate of the location
     */
    public Location(String name, double xCoord, double yCoord) {
        this.name = name;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
    }

    /**
     * Getter for name location
     * @return location name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Getter of y coordinate of the location
     * @return y coordinate
     */
    public double getYCoord() {
        return this.yCoord;
    }

    /**
     * Getter of x coordinate of the location
     * @return x coordinate
     */
    public double getXCoord() {
        return this.xCoord;
    }

    /**
     * Setter of name of the location
     * @param name sets the name of the location
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Setter method for x coordinate
     * @param xCoord sets the x coordinate of the location
     */
    public void setXCoord(double xCoord) {
        this.xCoord = xCoord;
    }
    /**
     * Setter method for y coordinate
     * @param yCoord sets the y coordinate of the location
     */
    public void setYCoord(double yCoord) {
        this.yCoord = yCoord;
    }

    /**
     * Overriding the equals method: compares 2 location names
     * @param o   the reference object with which to compare.
     * @return true if names are equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Location)) return false;
        Location location = (Location) o;
        return Objects.equals(name, location.name);
    }

    /**
     * Overriding hashCode method
     * @return hash code based on the name
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    /**
     * Overriding the toString method
     * @return the string description of the location
     */
    @Override
    public String toString() {
        return "Location{name='" + this.name +
                "', xCoord=" + this.xCoord +
                ", yCoord=" + this.yCoord + "}";
    }
}
