import java.util.*;

/** Container class to different classes, that makes the whole
 * set of classes one class formally.
 */
public class GraphTask {

   /** Main method. */
   public static void main (String[] args) {
      GraphTask a = new GraphTask();
      a.run();
   }

   /** Actual main method to run examples and everything. */
   public void run() {
       Vertex a = new Vertex("A");
       Graph g = new Graph ("G", a);

       String[] vertices = {"B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "R"};
       for (String vertex: vertices) {
           g.createVertex(vertex);
       }

       String[] arcs = {"aA_B", "aA_F", "aF_D", "aD_C", "aC_A", "aD_B", "aB_E", "aE_O", "aO_K", "aK_L", "aK_N", "aA_G", "aG_I", "aI_O", "aO_M", "aM_R", "aM_J", "aG_H", "aH_J"};
       for (String arc : arcs) {
           g.createArc(arc);
       }

       System.out.println("Given graph: " + g);

       System.out.println("Results of the search: ");
       for (int hops = 1; hops <= 5; hops++) {
           List<Vertex> kHopNeighbors = g.findKHopNeighbors(a, hops);
           System.out.println("Out-neighbors at " + hops + " hops from the vertex " + a + " are: " + kHopNeighbors + ".");
       }

   }

   /**
    * Represents a vertex in a graph.
    * Stores its identifier and a list of neighboring vertices.
    * The visited flag is used during graph traversal - the idea is taken from https://www.youtube.com/watch?v=9Oev6UgLhiI
    */
   class Vertex {

      private String id;
      private Vertex next;
      private Arc first;
      private int info = 0;
      private List<Vertex> neighbors = new ArrayList<>();
      private boolean visited = false;

      Vertex (String s, Vertex v, Arc e) {
         id = s;
         next = v;
         first = e;
      }

      Vertex (String s) {
         this (s, null, null);
      }

      @Override
      public String toString() {
         return id;
      }

       /**
        * Give the list of neighbors
        * @return list of vertices
        */
      public List<Vertex> getNeighbors() {
          return neighbors;
      }
   }


   /** Arc represents one arrow in the graph. Two-directional edges are
    * represented by two Arc objects (for both directions).
    */
   class Arc {

      private String id;
      private Vertex target;
      private Arc next;
      private int info = 0;

      Arc (String s, Vertex v, Arc a) {
         id = s;
         target = v;
         next = a;
      }

      Arc (String s) {
         this (s, null, null);
      }

      @Override
      public String toString() {
         return id;
      }
   } 


   /**
    * Create a graph.
    * Graph represents a graph structure with vertices and arcs.
    * Contains methods for creating random trees and simple graphs, adjacency matrices and finding K-hop neighbors of vertices.
    */ 
   class Graph {

      private String id;
      private Vertex first;
      private int info = 0;

      Graph (String s, Vertex v) {
         id = s;
         first = v;
      }

      Graph (String s) {
         this (s, null);
      }

      @Override
      public String toString() {
         String nl = System.getProperty ("line.separator");
         StringBuffer sb = new StringBuffer (nl);
         sb.append (id);
         sb.append (nl);
         Vertex v = first;
         while (v != null) {
            sb.append (v.toString());
            sb.append (" -->");
            Arc a = v.first;
            while (a != null) {
               sb.append (" ");
               sb.append (a.toString());
               sb.append (" (");
               sb.append (v.toString());
               sb.append ("->");
               sb.append (a.target.toString());
               sb.append (")");
               a = a.next;
            }
            sb.append (nl);
            v = v.next;
         }
         return sb.toString();
      }

      public Vertex createVertex (String vid) {
         Vertex res = new Vertex (vid);
         res.next = first;
         first = res;
         return res;
      }

       /**
        * Create an arc and adding the destination vertex to the list of neighbors of the origin vertex.
        * @param aid the id of an arc
        * @param from origin of the arc
        * @param to destination of the arc
        * @return the arc
        */
      public Arc createArc (String aid, Vertex from, Vertex to) {
         Arc res = new Arc (aid);
         res.next = from.first;
         from.first = res;
         res.target = to;

         if (!from.neighbors.contains(to)) {
             from.neighbors.add (to);
         }

         return res;
      }

       /**
        * Create an arc only by its name considering the incident vertices do exist
        * @param aid the id of the arc
        * @return the arc
        */
      public Arc createArc (String aid) {
          String[] vertices = splitArcName(aid);
          Vertex from = findVertex(vertices[0]);
          if (from == null) {
              throw new IllegalArgumentException ("Vertex " + from + " does not exist.");
          }
          Vertex to = findVertex(vertices[1]);
          if (to == null) {
              throw new IllegalArgumentException ("Vertex " + to + " does not exist.");
          }
          return createArc(aid, from, to);
      }

      /**
       * Give the first vertex of the graph.
       * @return first vertex.
       */
      public Vertex getFirstVertex() {
          return first;
      }

       /**
        * Find the vertex by its id
        * @param vertex id of the vertex
        * @return the vertex
        */
      public Vertex findVertex (String vertex) {
          Vertex current = first;
          while (current != null) {
              if (current.id.equals(vertex)) {
                  return current;
              }
              current = current.next;
          }
          return null;
      }

       /**
        * Split the name of the arc into the names of the vertices considering the arc's name was made in format
        * "a" + nameOfSourceVertex + "_" + nameOfDestinationVertex
        * @param arc name of the arc
        * @return the names of incident vertices
        */
       public String[] splitArcName (String arc) {
           return arc.substring(1).split("_");
       }

      /**
       * Create a connected undirected random tree with n vertices.
       * Each new vertex is connected to some random existing vertex.
       * @param n number of vertices added to this graph
       */
      public void createRandomTree (int n) {
         if (n <= 0)
            return;
         Vertex[] varray = new Vertex [n];
         for (int i = 0; i < n; i++) {
            varray [i] = createVertex ("v" + String.valueOf(n-i));
            if (i > 0) {
               int vnr = (int)(Math.random()*i);
               createArc ("a" + varray [vnr].toString() + "_"
                  + varray [i].toString(), varray [vnr], varray [i]);
               createArc ("a" + varray [i].toString() + "_"
                  + varray [vnr].toString(), varray [i], varray [vnr]);
            } else {}
         }
      }

      /**
       * Create an adjacency matrix of this graph.
       * Side effect: corrupts info fields in the graph
       * @return adjacency matrix
       */
      public int[][] createAdjMatrix() {
         info = 0;
         Vertex v = first;
         while (v != null) {
            v.info = info++;
            v = v.next;
         }
         int[][] res = new int [info][info];
         v = first;
         while (v != null) {
            int i = v.info;
            Arc a = v.first;
            while (a != null) {
               int j = a.target.info;
               res [i][j]++;
               a = a.next;
            }
            v = v.next;
         }
         return res;
      }

      /**
       * Create a connected simple (undirected, no loops, no multiple
       * arcs) random graph with n vertices and m edges.
       * @param n number of vertices
       * @param m number of edges
       */
      public void createRandomSimpleGraph (int n, int m) {
         if (n <= 0)
            return;
         if (n > 2500)
            throw new IllegalArgumentException ("Too many vertices: " + n);
         if (m < n-1 || m > n*(n-1)/2)
            throw new IllegalArgumentException 
               ("Impossible number of edges: " + m);
         first = null;
         createRandomTree (n);       // n-1 edges created here
         Vertex[] vert = new Vertex [n];
         Vertex v = first;
         int c = 0;
         while (v != null) {
            vert[c++] = v;
            v = v.next;
         }
         int[][] connected = createAdjMatrix();
         int edgeCount = m - n + 1;  // remaining edges
         while (edgeCount > 0) {
            int i = (int)(Math.random()*n);  // random source
            int j = (int)(Math.random()*n);  // random target
            if (i==j) 
               continue;  // no loops
            if (connected [i][j] != 0 || connected [j][i] != 0) 
               continue;  // no multiple edges
            Vertex vi = vert [i];
            Vertex vj = vert [j];
            createArc ("a" + vi.toString() + "_" + vj.toString(), vi, vj);
            connected [i][j] = 1;
            createArc ("a" + vj.toString() + "_" + vi.toString(), vj, vi);
            connected [j][i] = 1;
            edgeCount--;  // a new edge happily created
         }
      }

      /**
       * Find K-hop out-neighbors of vertex v at distance of hops edges.
       * @param v given vertex
       * @param hops given distance
       * @return list of vertices
       */
      public List<Vertex> findKHopNeighbors (Vertex v, int hops) {
          if (hops <= 0) {
              throw new IllegalArgumentException ("Hops were set to " + hops + ". Hops must be positive");
          }
          if (findVertex(v.toString()) == null) {
              throw new IllegalArgumentException ("Vertex " + v.toString() + " does not exist in this graph");
          }
          List<Vertex> currentHopNeighbors = new LinkedList<>();
          currentHopNeighbors.add(v);
          v.visited = true;

          List<Vertex> nextHopNeighbors = new LinkedList<>();

          List<Vertex> visitedVertices = new LinkedList<>();
          visitedVertices.add(v);

          for (int currentHop = 1; currentHop <= hops; currentHop++) {
              findNextHopNeighbors(currentHopNeighbors, nextHopNeighbors, visitedVertices);
              if (nextHopNeighbors.isEmpty()) {
                  resetVisited(visitedVertices);
                  if (currentHop == 1) {
                      throw new IllegalArgumentException ("Vertex " + v + " has no out-neighbors.");
                  }
                  throw new RuntimeException("Cannot find out-neighbors at " + hops + " hops from vertex " + v + ". " + "The farthest reachable vertices are: " + currentHopNeighbors + " at " + (currentHop - 1) + " hops." );
              }
              currentHopNeighbors =  nextHopNeighbors;
              nextHopNeighbors = new LinkedList<>();
          }
          resetVisited(visitedVertices);
          return currentHopNeighbors;
      }

      /**
       * Find out-neighbors of all vertices in the list that were not visited before.
       * @param currentHop list of vertices of current hop from original vertex
       * @param nextHop list of vertices of the next hop from original vertex
       * @param visitedVertices list of vertices visited through th e whole search
       */
      private void findNextHopNeighbors (List<Vertex> currentHop, List<Vertex> nextHop, List<Vertex> visitedVertices) {
          for (Vertex currentVertex : currentHop) {
              for (Vertex nextVertex : currentVertex.neighbors) {
                  if (!nextVertex.visited) {
                      nextHop.add(nextVertex);
                      nextVertex.visited = true;
                      visitedVertices.add(nextVertex);
                  }
              }
          }
      }

      /**
       * Reset the flag visited of all visited vertices back to false.
       * @param visited the list of all visited vertices
       */
      private void resetVisited (List<Vertex> visited) {
          for (Vertex v : visited) {
              v.visited = false;
          }
      }

   }
} 

