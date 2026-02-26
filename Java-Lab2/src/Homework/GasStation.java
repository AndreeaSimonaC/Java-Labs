package Homework;
/**
 * This class represents a GasStation Location that has a price for gas.
 */
public non-sealed class GasStation extends Location {
    private double gasPrice;
    /*
     * This is the constructor of the class with the following parameters needed when instantiating an object:
     * @param name: name of the gas station
     * @param xCoord: x coordinate of the gas station on the map
     * @param yCoord: y coordinate of the gas station on the map
     * @param gasPrice: price of gas at the gas station
     */
    public GasStation(String name, double xCoord, double yCoord, double gasPrice) {
        super(name, xCoord, yCoord);
        this.gasPrice = gasPrice;
    }
    /**
     * Getter method for gas price: returns the gas price
     * @return returns the gas price
     */
    public double getGasPrice() {
        return gasPrice;
    }
    /**
     * Setter method for gas price: sets the value for the gas price
     * @param gasPrice sets the value for the gas price
     */
    public void setGasPrice(double gasPrice) {this.gasPrice = gasPrice;}

    /**
     * Overriding the toString method: Returns a description of the object created
     * @return description of the object created
     */
    @Override
    public String toString() {
        return "GasStation{" +
                "name='" + getName() + '\'' +
                ", xCoord" + getXCoord() +
                ", yCoord" + getYCoord() +
                "gasPrice=" + gasPrice +
                '}';
    }
}
