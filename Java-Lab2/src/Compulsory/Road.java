package Compulsory;

public class Road {
    private String type;
    private int length;
    private float speedLimit;

    public Road() {
    }

    public Road(String type, int length, float speedLimit) {
        this.type = type;
        this.length = length;
        this.speedLimit = speedLimit;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getLength() {
        return this.length;
    }

    public void setSpeedLimit(float speedLimit) {
        this.speedLimit = speedLimit;
    }

    public float getSpeedLimit() {
        return this.speedLimit;
    }

    public String toString() {
        return "Road{type='" + this.type + "', length=" + this.length + ", speedLimit=" + this.speedLimit + "}";
    }
}
