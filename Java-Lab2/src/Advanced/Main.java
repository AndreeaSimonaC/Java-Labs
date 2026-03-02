package Advanced;

import Homework.*;

public class Main {

    public static void main(String[] args) {

        Problem problem = new Problem(10, 10);

        City city1 = new City("Madrid", 10, 20, 300000);
        City city2 = new City("Tokyo", 100, 200, 3000000);
        Airport airport = new Airport("Airport", 50, 80, 5);
        GasStation gas = new GasStation("Shell", 60, 30, 10.5);

        problem.addLocation(city1);
        problem.addLocation(city2);
        problem.addLocation(airport);
        problem.addLocation(gas);

        problem.addRoad(new Road(RoadType.MAIN, 300, 120, city1, city2));
        problem.addRoad(new Road(RoadType.ADJACENT, 200, 100, city2, airport));
        problem.addRoad(new Road(RoadType.UNTRACKED, 100, 50, airport, gas));

        System.out.println("Shortest route:");
        Solution s1 = problem.findBestRoute(city1, gas, false);
        if (s1 != null) s1.printSolution();

        System.out.println("Fastest route:");
        Solution s2 = problem.findBestRoute(city1, gas, true);
        if (s2 != null) s2.printSolution();
    }
}