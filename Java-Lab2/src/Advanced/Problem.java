package Advanced;

import Homework.Location;
import Homework.Road;

public class Problem {

    private Location[] locations;
    private Road[] roads;
    private int locationNumber;
    private int roadNumber;

    public Problem(int maxLocations, int maxRoads) {
        locations = new Location[maxLocations];
        roads = new Road[maxRoads];
        locationNumber = 0;
        roadNumber = 0;
    }

    public Location[] getLocations() {return locations;}

    public boolean addLocation(Location location) {
        for (int i = 0; i < locationNumber; i++) {
            if (locations[i].equals(location)) {return false;}
        }
        locations[locationNumber++] = location;
        return true;
    }
    public boolean addRoad(Road road) {
        for (int i = 0; i < roadNumber; i++) {
            if (roads[i].equals(road)) {return false;}
        }
        roads[roadNumber++] = road;
        return true;
    }
    private int getLocationIndex(Location location) {
        for (int i = 0; i < locationNumber; i++) {
            if (locations[i].equals(location)) {return i;}
        }
        return -1;
    }
/*
Dijkstra:
- set distance for all nodes to infinity
- set distance of source to 0
- loop: choose unvisited node with the shortest path, mark as visited, update distance to its neighbors
- until: we reach the destination or there are no more nodes accessible
- previous: reconstruct the path
 */
    public Solution findBestRoute(Location source, Location destination, boolean fastest) {
        //for Solution, we need a source, destination, and verify if the path is the fastest
        int n = locationNumber;
        double[] distance = new double[n];
        boolean[] visited = new boolean[n];
        int[] previous = new int[n];
        //set distance for all nodes to infinity, not visited and no previous
        for (int i = 0; i < n; i++) {
            distance[i] = Double.MAX_VALUE;
            visited[i] = false;
            previous[i] = -1;
        }
        //get location index for source and destination
        int sourceIndex = getLocationIndex(source);
        int destIndex = getLocationIndex(destination);
        //if -1 => null
        if (sourceIndex == -1 || destIndex == -1) { return null;}

        distance[sourceIndex] = 0;

        //counter from 0 to n
        for (int step = 0; step < n; step++) {

            int minIndex = -1;
            double minDistance = Double.MAX_VALUE;
            //if i not visited and distance is less than minimum distance
            //minDist updates to distance[i]
            //minIndex updates to i
            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < minDistance) {
                    minDistance = distance[i];
                    minIndex = i;
                }
            }

            if (minIndex == -1) {break;}
            //visiting minIndex
            visited[minIndex] = true;
            //check for roads
            for (int i = 0; i < roadNumber; i++) {
                Road road = roads[i];
                if (road.getSource().equals(locations[minIndex])) {
                    int neighborIndex = getLocationIndex(road.getDestination());
                    double cost;
                    //fastest means cost = length/speed
                    if (fastest) { cost = (double) road.getLength() / road.getSpeedLimit(); }
                    else {cost = road.getLength();}
                    //check if distance + cost is less than if we visited the neighbor
                    if (distance[minIndex] + cost < distance[neighborIndex]) {
                        //if so, neighbor distance takes min = cost
                        distance[neighborIndex] = distance[minIndex] + cost;
                        previous[neighborIndex] = minIndex;
                    }
                }
            }
        }
        //if distance to destination is MAX_VALUE, as we initialized it to "infinity" than return null
        if (distance[destIndex] == Double.MAX_VALUE) {return null;}

        Location[] path = new Location[n];
        int count = 0;

        int current = destIndex;

        while (current != -1) {
            path[count++] = locations[current];
            current = previous[current];
        }

        for (int i = 0; i < count / 2; i++) {
            Location temp = path[i];
            path[i] = path[count - i - 1];
            path[count - i - 1] = temp;
        }
        return new Solution(path, count, distance[destIndex]);
    }
}