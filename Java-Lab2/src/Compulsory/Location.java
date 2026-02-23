package Compulsory;

public class Location {
    private String name;
    private String type;
    private double xCoord;
    private double yCoord;

    public Location() {
    }

    public Location(String name, String type, double xCoord, double yCoord) {
        this.name = name;
        this.type = type;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public double getYCoord() {
        return this.yCoord;
    }

    public double getXCoord() {
        return this.xCoord;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setXCoord(double xCoord) {
        this.xCoord = xCoord;
    }

    public void setYCoord(double yCoord) {
        this.yCoord = yCoord;
    }

    public String toString() {
        return "Location{name='" + this.name + "', type='" + this.type + "', xCoord=" + this.xCoord + ", yCoord=" + this.yCoord + "}";
    }
}
