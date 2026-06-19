import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

/** Testklass.
 * @author jaanus
 */
public class GraphTaskTest {

    @Test (timeout = 1000)
    public void testFindNeighbors() {
        GraphTask testing = new GraphTask();
        GraphTask.Vertex a = testing.new Vertex("A");
        GraphTask.Graph g = testing.new Graph("G", a);
        String[] vertices = {"B", "C", "D", "E", "F", "G"};
        for (String v : vertices) {
            g.createVertex(v);
        }
        String[] arcs = {"aA_B", "aB_C", "aB_D", "aC_E", "aC_F", "aA_G"};
        for (String arc : arcs) {
            g.createArc(arc);
        }

        List<GraphTask.Vertex> neighbors1 = g.findKHopNeighbors(a, 1);
        assertEquals("Given graph: " + g + " has out-neighbors at 1 hop: ","[B, G]", neighbors1.toString());
        List<GraphTask.Vertex> neighbors2 = g.findKHopNeighbors(a, 2);
        assertEquals("Given graph: " + g + " has out-neighbors at 2 hops: ","[C, D]", neighbors2.toString());
        List<GraphTask.Vertex> neighbors3 = g.findKHopNeighbors(a, 3
        );
        assertEquals("Given graph: " + g + " has out-neighbors at 3 hops: ","[E, F]", neighbors3.toString());
    }

    @Test (timeout = 1000)
    public void testVertexNotInGraph() {
        GraphTask testing = new GraphTask();
        GraphTask.Vertex a = testing.new Vertex("A");
        GraphTask.Graph g = testing.new Graph("G", a);
        GraphTask.Vertex o = testing.new Vertex("O");
        GraphTask.Graph h = testing.new Graph("H", o);
        GraphTask.Vertex r =  testing.new Vertex("R");
        h.createVertex("aO_R");
        List<GraphTask.Vertex> neighbors = g.findKHopNeighbors(o, 1);
    }

   @Test (timeout=20000)
   public void test20_000Vertices() {
      GraphTask testing = new GraphTask();
      GraphTask.Graph g = testing.new Graph("G");
      g.createRandomTree(20000);

      long startTime = System.currentTimeMillis();
      g.findKHopNeighbors(g.getFirstVertex(), 25);
      long endTime = System.currentTimeMillis();

      System.out.println("The method took " + (endTime - startTime) + " milliseconds to complete work on the graph with 20_000 vertices.");
   }

   @Test (timeout = 1000)
   public void testNoNeighbors() {
       GraphTask testing = new GraphTask();
       GraphTask.Vertex a = testing.new Vertex("A");
       GraphTask.Graph g = testing.new Graph("G", a);
       g.findKHopNeighbors(a, 1);
   }

    @Test (timeout = 1000)
    public void testSelfLoop() {
       GraphTask testing = new GraphTask();
       GraphTask.Vertex a = testing.new Vertex("A");
       GraphTask.Graph g = testing.new Graph("G", a);
       g.createArc("aA_A", a, a);
       System.out.println("The vertex " + a + " has an arc into following vertices: " + a.getNeighbors());
       g.findKHopNeighbors(a, 1);
    }

    @Test (timeout=1000)
    public void testSecondSearch() {
       GraphTask testing = new GraphTask();
       GraphTask.Vertex a = testing.new Vertex("A");
       GraphTask.Graph g = testing.new Graph("G", a);
       String[] vertices = {"B", "C", "D", "E", "F", "G"};
       for (String v : vertices) {
           g.createVertex(v);
       }
       String[] arcs = {"aA_B", "aB_C", "aB_D", "aC_E", "aC_F", "aA_G"};
       for (String arc : arcs) {
           g.createArc(arc);
       }
       List<GraphTask.Vertex> neighbors1 = g.findKHopNeighbors(a, 2);
       List<GraphTask.Vertex> neighbors2 = g.findKHopNeighbors(a, 2);
       assertEquals ("The second search on the same graph gives different result.", neighbors1,
                neighbors2);
    }

    @Test (timeout = 1000)
    public void testNegativeHops() {
        GraphTask testing = new GraphTask();
        GraphTask.Vertex a = testing.new Vertex("A");
        GraphTask.Graph g = testing.new Graph("G", a);
        String[] vertices = {"B", "C", "D", "E", "F", "G"};
        for (String v : vertices) {
            g.createVertex(v);
        }
        String[] arcs = {"aA_B", "aB_C", "aB_D", "aC_E", "aC_F", "aA_G"};
        for (String arc : arcs) {
            g.createArc(arc);
        }

        List<GraphTask.Vertex> neighbors = g.findKHopNeighbors(a, -2);
    }

}

