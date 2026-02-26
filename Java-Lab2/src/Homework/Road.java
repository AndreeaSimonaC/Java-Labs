package Homework;

import java.util.Objects;

/**
 * Class that represents a road between 2 locations
 * A road has a type, length, speedLimit, source and destination
 */
public class Road {
    private RoadType type;
    private int length;
    private float speedLimit;
    private Location source;
    private Location destination;

    /**
     * Constructor of the class, when instantiating an object:
     * @param type type of the road
     * @param length length of the road
     * @param speedLimit speedLimit of the road
     * @param source starting location of the road
     * @param destination ending location of the road
     */
    public Road(RoadType type, int length, float speedLimit, Location source, Location destination) {
        this.type = type;
        this.length = length;
        this.speedLimit = speedLimit;
        this.source = source;
        this.destination = destination;
    }

    /**
     * Getter for type of the road
     * @return type of the road
     */
    public RoadType getType() {
        return type;
    }

    /**
     * Setter for type of the road
     * @param type sets type of the road
     */
    public void setType(RoadType type) {
        this.type = type;
    }
    /**
     * Getter for length of the road
     * @return length of the road
     */
    public int getLength() {
        return length;
    }
    /**
     * Setter for length of the road
     * @param length sets length of the road
     */
    public void setLength(int length) {
        this.length = length;
    }
    /**
     * Getter for speed limit of the road
     * @return speed limit of the road
     */
    public float getSpeedLimit() {
        return speedLimit;
    }
    /**
     * Setter for speedLimit of the road
     * @param speedLimit sets speedLimit of the road
     */
    public void setSpeedLimit(float speedLimit) {
        this.speedLimit = speedLimit;
    }
    /**
     * Getter for source of the road
     * @return source of the road
     */
    public Location getSource() {
        return source;
    }
    /**
     * Setter for source of the road
     * @param source sets source of the road
     */
    public void setSource(Location source) {
        this.source = source;
    }
    /**
     * Getter for destination of the road
     * @return destination of the road
     */
    public Location getDestination() {
        return destination;
    }
    /**
     * Setter for destination of the road
     * @param destination sets destination of the road
     */
    public void setDestination(Location destination) {
        this.destination = destination;
    }

    /**
     * Compares two roads: they are equal if they have the same type and connect the same location
     * @param o   the reference object with which to compare.
     * @return true if the roads are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Road)) return false;
        Road road = (Road) o;
        return Objects.equals(source, road.source) &&
                Objects.equals(destination, road.destination) &&
                type == road.type;
    }

    /**
     * HashCode method of the road
     * @return hash code value;
     */
    @Override
    public int hashCode() {
        return Objects.hash(source, destination, type);
    }

    /**
     * String representation of a road object
     * @return string description of the road
     */
    @Override
    public String toString() {
        return "Road{" +
                "type=" + type +
                ", length=" + length +
                ", speedLimit=" + speedLimit +
                ", from=" + source.getName() +
                ", to=" + destination.getName() +
                '}';
    }
}
