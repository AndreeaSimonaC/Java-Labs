package Advanced;
import Homework.*;
import java.util.*;

/**
 * Converts a social network into a graph
 */
public class NetworkAnalyzer {
    private final Graph graph;

    /**
     * Constructor: builds graph from social network
     * - adds all profiles as vertices
     * - adds edges based on the relationships
     * @param network on which the graph is built
     */
    public NetworkAnalyzer(Network network) {

        graph = new Graph();
        /**
         * Add all profiles as vertices
         */
        for (Profile p : network.getProfiles()) {graph.addVertex(p);}
        /**
         * Add edges based on relationships
         */
        for (Profile p : network.getProfiles()) {
            /**
             * Only Person objects store relationships
             */
            if (p instanceof Person) {
                Person person = (Person) p;
                /**
                 * For each relationship, creates an edge
                 */
                for (Profile related : person.getRelationships().keySet()) {graph.addEdge(p, related);}
            }
        }
    }

    /**
     * Finds articulation points in the graph
     * - Articulation point: cut vertex: if removed, disconnects the graph
     * @return set of profiles that are articulation points
     */
    public Set<Profile> findArticulationPoints() {
        GraphAlgorithms algo = new GraphAlgorithms();
        return algo.findArticulationPoints(graph);
    }
}