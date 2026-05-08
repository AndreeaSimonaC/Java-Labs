package Homework;
/**
 * Problem class: it has an array of locations and an array of roads that connect them
 * Checks if there is a path between
 */
public class Problem {
    private Location[] locations;
    private Road[] roads;

    private int locationNumber;
    private int roadNumber;

    /**
     * Constructor of the class
     * @param maxLocations max number of locations
     * @param maxRoads max number of roads
     */
    public Problem(int maxLocations, int maxRoads) {
        locations = new Location[maxLocations];
        roads = new Road[maxRoads];
        locationNumber = 0;
        roadNumber = 0;
    }

    /**
     * Method that adds a location to the problem if it doesn't exist
     * @param location location to add
     * @return true if the location was added, false if it already existed or there is no space to add
     */
    public boolean addLocation(Location location) {
        for (int i = 0; i < locationNumber; i++) {
            if (locations[i].equals(location)) {
                return false;
            }
        }
        if (locationNumber >= locations.length) {
            return false;
        }
        locations[locationNumber] = location;
        locationNumber++;
        return true;
    }

    /**
     * Method that adds a road to the problem if it doesn't exist
     * @param road road to add
     * @return true if the road was added, false if it already existed or there is no space to add
     */
    public boolean addRoad(Road road) {
        for (int i = 0; i < roadNumber; i++) {
            if (roads[i].equals(road)) {return false;}
        }
        if (roadNumber >= roads.length) {return false;}
        roads[roadNumber] = road;
        roadNumber++;
        return true;
    }

    /**
     * Checks if a location exists in the problem
     * @param location location to check
     * @return true if the location exists, false otherwise
     */
    public boolean doesLocationExist(Location location) {
        for (int i = 0; i < locationNumber; i++) {
            if (locations[i].equals(location)) {return true;}
        }
        return false;
    }

    /**
     * Determines if the problem instance if valid
     * (all roads have length > 0, and they connect locations that exist)
     * @return true if the problem is valid, false otherwise
     */
    public boolean isProblemValid() {
        for (int i = 0; i < roadNumber; i++) {
            Road road = roads[i];
            if (road.getLength() <= 0) return false;
            if (!doesLocationExist(road.getSource()) || !doesLocationExist(road.getDestination())) return false;
        }
        return true;
    }

    /**
     * Determines if someone can move from
     * source location to destination location
     * using the roads that exist
     * algorithm used: bfs
     * @param source starting location
     * @param destination destination location
     * @return true if there is a path, false otherwise
     */
    public boolean canMove(Location source, Location destination) {
        if (!doesLocationExist(source) || !doesLocationExist(destination)) return false;
        boolean[] visited = new boolean[locationNumber];
        Location[] locationsToVisit = new Location[locationNumber];

        int currentPosition = 0;
        int nextAvailablePosition = 0;

        locationsToVisit[nextAvailablePosition++] = source;
        //while currentpos < next available,

        while (currentPosition < nextAvailablePosition) {
            Location currentLocation = locationsToVisit[currentPosition++];
            //check if we reached destination
            if (currentLocation.equals(destination)) return true;
            //if node not visited, visit and then check the roads
            int index = getLocationIndex(currentLocation);
            if (index != -1) visited[index] = true;

            for (int i = 0; i < roadNumber; i++) {
                //if current road = current location
                if (roads[i].getSource().equals(currentLocation)) {
                    //nextlocation is road of current location calling get Dest
                    Location nextLocation = roads[i].getDestination();
                    int nextIndex = getLocationIndex(nextLocation);
                    if (nextIndex != -1 && !visited[nextIndex]) {
                        locationsToVisit[nextAvailablePosition++] = nextLocation;
                        visited[nextIndex] = true;
                    }
                }
            }
        }
        return false;
    }
    /**
     * Method to return the index of a location in the array
     * @param location location to search
     * @return index of the location, -1 if the location doesn't exist
     */
    private int getLocationIndex(Location location) {
        for(int i = 0; i<locationNumber; i++) {
            if(locations[i].equals(location)) return i;
        }
        return -1;
    }
}