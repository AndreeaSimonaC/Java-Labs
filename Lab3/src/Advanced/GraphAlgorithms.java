package Advanced;
import Homework.Profile;
import java.util.*;

/**
 * Implementation of Tarjan's alg to find articulation points in undirected graph
 */
public class GraphAlgorithms {

    private Map<Profile, Integer> disc;//discovery time
    private Map<Profile, Integer> low; //lowest reachable time
    private Map<Profile, Profile> parent;//parent in DFS tree
    private Set<Profile> visited;
    private Set<Profile> articulationPoints;
    private int time;

    /**
     * Construction initializes all data structures
     */
    public GraphAlgorithms() {
        disc = new HashMap<>();
        low = new HashMap<>();
        parent = new HashMap<>();
        visited = new HashSet<>();
        articulationPoints = new HashSet<>();
        time = 0;
    }

    /**
     * Find articulation points
     * @param graph input graph
     * @return set of articulation points
     */
    public Set<Profile> findArticulationPoints(Graph graph) {
        /**
         * For each vertex, start DFS if not visited
         */
        for (Profile p : graph.getVertices()) {if (!visited.contains(p)) {dfs(graph, p);}}
        return articulationPoints;
    }

    /**
     * DFS algorithm: assign discovery time, calculate low values, detect articulation points
     * @param graph
     * @param u
     */
    private void dfs(Graph graph, Profile u) {

        visited.add(u);
        //Set discovery time
        disc.put(u, time);
        low.put(u, time);
        time++;

        int children = 0;
        //Check neighbors
        for (Profile v : graph.getNeighbors(u)) {
            if (!visited.contains(v)) {
                parent.put(v, u);
                children++;
                dfs(graph, v);
                //update low value
                low.put(u, Math.min(low.get(u), low.get(v)));
                //If u is root and has 2+ children
                if (!parent.containsKey(u) && children > 1) {articulationPoints.add(u);}
                //If u is not root and child v cannot reach ancestor of u
                if (parent.containsKey(u) && low.get(v) >= disc.get(u)) {articulationPoints.add(u);}
            } else if (!v.equals(parent.get(u))) {
                //back edge found
                low.put(u, Math.min(low.get(u), disc.get(v)));}
        }
    }
}