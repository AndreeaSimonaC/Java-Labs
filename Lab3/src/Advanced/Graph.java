package Advanced;
import Homework.Profile;
import java.util.*;

/**
 * Graph: represents an undirected graph
 * Nodes are Profile Objects
 * Edges are relationships between profiles
 * Adjacency list representation: Mapping profiles and lists profiles
 */
public class Graph {
    /**
     * Graph structure:
     * For each Profile (node), we store a list of its neighbors
     */
    private Map<Profile, List<Profile>> adjacencyList;

    /**
     * Construtor initializez an empty adjacency list
     */
    public Graph() {
        adjacencyList = new HashMap<>();
    }

    /**
     * Add a node to the graph:
     * if the node exists, do nothing
     * @param p is the profile to be added as vertex
     */
    public void addVertex(Profile p) {
        /**
         * If vertex not already in map, create empty neighbor list
         */
        if (!adjacencyList.containsKey(p)) {adjacencyList.put(p, new ArrayList<>());}
    }

    /**
     * add edge between p1 and p2
     * -p1 becomes neighbor of p2 and p2 neighbor of p1
     * @param p1 first node
     * @param p2 second node
     */
    public void addEdge(Profile p1, Profile p2) {
        /**
         * add two vertices that exist
         */
        addVertex(p1);
        addVertex(p2);

        adjacencyList.get(p1).add(p2);
        adjacencyList.get(p2).add(p1);
    }

    /**
     * Return neighbors of a vertex
     * @param p vertex
     * @return list of adjacent vertices
     */
    public List<Profile> getNeighbors(Profile p) {
        return adjacencyList.get(p);
    }

    /**
     * Return all vertices in the graph
     * @return returns set of nodes
     */
    public Set<Profile> getVertices() {
        return adjacencyList.keySet();
    }
}
