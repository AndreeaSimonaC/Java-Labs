package Homework;

/**
 * Main class: testing the implementation of location and road problem
 */
public class Main {
    /**
     * Creates objects and adds to the problem and checks for valid paths
     * @param args command-line arguments (none)
     */
    public static void main(String[] args) {

        Problem problem = new Problem(10, 10);

        City cityOne = new City("Madrid", 10, 20, 300000);
        City cityTwo = new City("Tokyo", 100, 200, 3000000);

        Airport airportOne = new Airport("Charleroi", 50, 80, 9);
        GasStation gasStationOne = new GasStation("Shell", 60, 30, 10.99);

        problem.addLocation(cityOne);
        problem.addLocation(cityTwo);
        problem.addLocation(airportOne);
        problem.addLocation(gasStationOne);

        Road roadOne = new Road(RoadType.MAIN, 300, 300, cityOne, cityTwo);
        Road roadTwo = new Road(RoadType.ADJACENT, 200, 200, cityTwo, airportOne);
        Road roadThree = new Road(RoadType.UNTRACKED, 100, 100, airportOne, gasStationOne);

        problem.addRoad(roadOne);
        problem.addRoad(roadTwo);
        problem.addRoad(roadThree);

        System.out.println("Problem valid: " + problem.isProblemValid());
        System.out.println("Moving from Madrid to Shell? " + problem.canMove(cityOne, gasStationOne));
        System.out.println("Moving from Shell to Madrid? " + problem.canMove(gasStationOne, cityOne));

    }
}