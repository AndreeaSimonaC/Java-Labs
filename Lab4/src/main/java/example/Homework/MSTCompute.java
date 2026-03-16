package example.Homework;
import org.jgrapht.graph.DefaultWeightedEdge; // Edge in graph
import org.jgrapht.graph.SimpleWeightedGraph; // Graph with "weight": cost/values/etc
import org.jgrapht.alg.spanning.KruskalMinimumSpanningTree;
import java.util.*;

public class MSTCompute {

    public static MST minimumSolution(City city) {
        //Creating weighted graph: vertex is intersection, edge is defaultWeightedGraph
        SimpleWeightedGraph<Intersection, DefaultWeightedEdge> graph = new SimpleWeightedGraph<>(DefaultWeightedEdge.class);
        //Adding vertexes
        for (Intersection i : city.getIntersections()) graph.addVertex(i);
        //Adding edges
        for (Street s : city.getStreets()) {
            DefaultWeightedEdge e = graph.addEdge(s.getIntersectionOne(), s.getIntersectionTwo());
            if (e != null) {graph.setEdgeWeight(e, s.getLength());}
        }
        //Kruskal: calculates the MST
            //Sort edges, add the smallest cost, if it creates a cycle, we don't add it, repeat until v-1 edges
        KruskalMinimumSpanningTree<Intersection, DefaultWeightedEdge> mst = new KruskalMinimumSpanningTree<>(graph);
        //Store streets that are in MST
        List<Street> result = new ArrayList<>();
        //Initial cost
        double cost = 0;
        //Iterate edges
        for (DefaultWeightedEdge e : mst.getSpanningTree().getEdges()) {
            //two intersections connected with an edge
            Intersection a = graph.getEdgeSource(e);
            Intersection b = graph.getEdgeTarget(e);
            //for each street: search the street that connects the same intersections
            for (Street s : city.getStreets())
                //check if the street connects the same intersections
                if ((s.getIntersectionOne().equals(a) && s.getIntersectionTwo().equals(b)) || (s.getIntersectionOne().equals(b) && s.getIntersectionTwo().equals(a))) {
                    //add street in MST
                    result.add(s);
                    //add cost
                    cost += s.getLength();
                }
        }
        return new MST(result, cost);
    }
}