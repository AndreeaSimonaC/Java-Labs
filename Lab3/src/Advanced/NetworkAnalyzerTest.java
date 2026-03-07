package Advanced;

import Homework.*;
import org.testng.annotations.Test;

import java.util.Set;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

/**
 * Test for articulation point detection
 */
public class NetworkAnalyzerTest {
    /**
     * Tests chain graph: A-B-C
     * Removing B disconnects A and C
     * So B is articulation point
     */
    @Test
    public void testArticulationPointInChain() {
        Network network = new Network();
        Person a = new Person("A", 1, "City", "01-01-2000");
        Person b = new Person("B", 2, "City", "01-01-2000");
        Person c = new Person("C", 3, "City", "01-01-2000");

        a.addRelationship(b, "friend");
        b.addRelationship(c, "friend");

        network.addProfile(a);
        network.addProfile(b);
        network.addProfile(c);

        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);

        Set<Profile> articulationPoints = analyzer.findArticulationPoints();
        //Expected only B
        assertTrue(articulationPoints.contains(b));
        assertEquals(1, articulationPoints.size());
    }

    /**
     * Test cycle graph: A-B-C-A
     * Removing any node still leaves the graph connected
     * So there are no articulation points
     */
    @Test
    public void testNoArticulationInCycle() {
        Network network = new Network();

        Person a = new Person("A", 1, "City", "01-02-2003");
        Person b = new Person("B", 2, "City", "04-05-2006");
        Person c = new Person("C", 3, "City", "07-08-2009");

        a.addRelationship(b, "friend");
        b.addRelationship(c, "friend");
        c.addRelationship(a, "friend");

        network.addProfile(a);
        network.addProfile(b);
        network.addProfile(c);

        NetworkAnalyzer analyzer = new NetworkAnalyzer(network);
        Set<Profile> articulationPoints = analyzer.findArticulationPoints();
        assertTrue(articulationPoints.isEmpty());
    }
}