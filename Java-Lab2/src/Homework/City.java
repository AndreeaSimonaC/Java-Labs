package Homework;

/**
 * This class represents a City Location that has a number for population
 */
public non-sealed class City extends Location {
    private int population;

    /**
     * This is the constructor of the class with the following parameters needed when instantiating an object:
     * @param name: name of the city
     * @param xCoord: x coordinate of the City on the map
     * @param yCoord: y coordinate of the City on the map
     * @param population: number for the population of the City
     */
    public City(String name, double xCoord, double yCoord, int population) {
        super(name, xCoord, yCoord);
        this.population = population;
    }
    /**
     * Getter method for population: return the number for City's population
     * @return number for City's population
     */
    public int getPopulation() {return population;}

    /**
     * Setter method for population: sets the number for City's population
     * @param population sets the number for City's population
     */
    public void setPopulation(int population) {
        this.population = population;
    }
    /**
     * Overriding the toString method: Returns a description of the object created
     * @return description of the object created
     */
    @Override
    public String toString() {
        return "City{" +
                "name='" + getName() + '\'' +
                ", xCoord=" + getXCoord() +
                ", yCoord=" + getYCoord() +
                ", population=" + population +
                '}';
    }
}
