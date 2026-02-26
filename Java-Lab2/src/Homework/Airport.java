package Homework;
/**
 * This class represents an Airport Location that has a number of terminals.
 */
public non-sealed class Airport extends Location {
    private int terminals;

    /**
     * This is the constructor of the class with the following parameters needed when instantiating an object:
     * @param name: name of the airport
     * @param xCoord: x coordinate of the airport on the map
     * @param yCoord: y coordinate of the airport on the map
     * @param terminals: number of terminals of the airport
     */
    public Airport(String name, double xCoord, double yCoord, int terminals) {
        super(name, xCoord, yCoord);
        this.terminals = terminals;
    }
    /**
     * Getter method for terminals: returns the number of terminals
     * @return number of terminals
     */
    public int getTerminals() { return terminals; }

    /**
     * Setter method for terminals: sets the number of terminals
     * @param terminals sets the number of terminals
     */
    public void setTerminals(int terminals) {this.terminals = terminals;}
    /**
     * Overriding the toString method: Returns a description of the object created
     * @return description of the object created
     */
    @Override
    public String toString() {
        return "Airport{" +
                "name='" + getName() + '\'' +
                ", xCoord" + getXCoord() +
                ", yCoord" + getYCoord() +
                "terminals=" + terminals +
                '}';
    }
}
