import java.util.*;

/**
 * Põhiklass, mis sisaldab kõiki graafi käsitlemiseks vajalikke sisemisi klasse
 * ning demonstreerib graafiga töötamist läbi erinevate näidete.
 */
public class GraphTask {

    /**
     * Programmi käivitamise meetod.
     * @param args käsurea argumendid (ei kasutata)
     */
    public static void main(String[] args) {
        GraphTask a = new GraphTask();
        a.run();
    }

    /**
     * Käivitab näidisprogrammi
     */
    public void run() {
        System.out.println("=== Test 1: Lihtne tee läbi kõrgeima tipu ===");
        System.out.println("=== TEST 1: Kõrgeima tipu leidmine ==="); Graph g1 = new Graph("G1"); Vertex v1 = g1.createVertex("v1"); Vertex v2 = g1.createVertex("v2"); Vertex v3 = g1.createVertex("v3"); Vertex v4 = g1.createVertex("v4"); Vertex v5 = g1.createVertex("v5"); v1.height = 5; v2.height = 10; v3.height = 15; v4.height = 20; v5.height = 12; System.out.println("Antud graaf:"); System.out.println("v1 (kõrgus=5), v2 (kõrgus=10), v3 (kõrgus=15), v4 (kõrgus=20), v5 (kõrgus=12)"); Vertex highest1 = g1.findHighestVertex(); System.out.println("Kõrgeim tipp: " + highest1.id);
        System.out.println();
        Graph g1 = new Graph("G1");
        g1.createRandomSimpleGraph(5, 6);

        Vertex v = g1.first;
        int h = 10;
        while (v != null) {
            v.height = h;
            h += 5;
            v = v.next;
        }

        v = g1.first;
        while (v != null) {
            Arc a = v.first;
            while (a != null) {
                a.weight = (int) (Math.random() * 10) + 1;
                a = a.next;
            }
            v = v.next;
        }

        Vertex start1 = g1.findVertexById("v2");
        Vertex end1 = g1.findVertexById("v4");
        Vertex highest1 = g1.findHighestVertex();

        System.out.println("Kõrgeim tipp: " + highest1.id);
        System.out.println("Tee läbi kõrgeima tipu (" + start1.id + " -> " + end1.id + "):");
        List<Arc> path1 = g1.findPathThroughHighest(start1, end1);
        System.out.println(path1);
        System.out.println();

        System.out.println("=== Test 2: Tee pudelikaelaga ===");
        Graph g2 = new Graph("G2");
        g2.createRandomSimpleGraph(5, 6);

        // Heights
        v = g2.first;
        h = 5;
        while (v != null) {
            v.height = h;
            h += 3;
            v = v.next;
        }

        // Custom weights to simulate "pudelikael"
        v = g2.first;
        while (v != null) {
            Arc a = v.first;
            while (a != null) {
                a.weight = (int) (Math.random() * 5) + 1; // keep one small weight as bottleneck
                a = a.next;
            }
            v = v.next;
        }

        Vertex start2 = g2.findVertexById("v1");
        Vertex end2 = g2.findVertexById("v5");
        Vertex highest2 = g2.findHighestVertex();

        System.out.println("Kõrgeim tipp: " + highest2.id);
        System.out.println("Tee läbi kõrgeima tipu (" + start2.id + " -> " + end2.id + "):");
        List<Arc> path2 = g2.findPathThroughHighest(start2, end2);
        System.out.println(path2);
        System.out.println();

        System.out.println("=== Test 3: Lihtne 4-tipuline graaf ===");
        Graph g3 = new Graph("G3");
        g3.createRandomSimpleGraph(4, 5);

        v = g3.first;
        h = 10;
        while (v != null) {
            v.height = h;
            h += 4;
            v = v.next;
        }

        v = g3.first;
        while (v != null) {
            Arc a = v.first;
            while (a != null) {
                a.weight = (int) (Math.random() * 10) + 1;
                a = a.next;
            }
            v = v.next;
        }

        Vertex start3 = g3.findVertexById("v1");
        Vertex end3 = g3.findVertexById("v4");
        Vertex highest3 = g3.findHighestVertex();

        System.out.println("Kõrgeim tipp: " + highest3.id);
        System.out.println("Tee läbi kõrgeima tipu (" + start3.id + " -> " + end3.id + "):");
        List<Arc> path3 = g3.findPathThroughHighest(start3, end3);
        System.out.println(path3);
        System.out.println();

        System.out.println("=== Test 4: Keerulisem 6-tipuline graaf ===");
        Graph g4 = new Graph("G4");
        g4.createRandomSimpleGraph(6, 10);

        v = g4.first;
        h = 12;
        while (v != null) {
            v.height = h;
            h += 2;
            v = v.next;
        }

        v = g4.first;
        while (v != null) {
            Arc a = v.first;
            while (a != null) {
                a.weight = (int) (Math.random() * 10) + 1;
                a = a.next;
            }
            v = v.next;
        }

        Vertex start4 = g4.findVertexById("v1");
        Vertex end4 = g4.findVertexById("v6");
        Vertex highest4 = g4.findHighestVertex();

        System.out.println("Kõrgeim tipp: " + highest4.id);
        System.out.println("Tee läbi kõrgeima tipu (" + start4.id + " -> " + end4.id + "):");
        List<Arc> path4 = g4.findPathThroughHighest(start4, end4);
        System.out.println(path4);
        System.out.println();

        System.out.println("=== Test 5: Suur graaf (jõudlus) ===");
        Graph g5 = new Graph("G5");
        g5.createRandomSimpleGraph(2000, 5000);

        v = g5.first;
        h = 1;
        while (v != null) {
            v.height = h;
            h++;
            v = v.next;
        }

        v = g5.first;
        while (v != null) {
            Arc a = v.first;
            while (a != null) {
                a.weight = (int) (Math.random() * 100) + 1;
                a = a.next;
            }
            v = v.next;
        }

        Vertex start5 = g5.first;           // start = first
        Vertex end5 = g5.findVertexById("v2000"); // end = last
        Vertex highest5 = g5.findHighestVertex();

        System.out.println("Kõrgeim tipp: " + highest5.id);
        System.out.println("Tee läbi kõrgeima tipu (" + start5.id + " -> " + end5.id + "):");
        List<Arc> path5 = g5.findPathThroughHighest(start5, end5);
        System.out.println("Path length: " + path5.size()); // avoid huge print
    }


    /**
     * Klass, mis esindab ühte graafitippu.
     * Tipp hoiab infot enda ID, kõrguse, distantsi, eellase ja väljuvate kaarte kohta.
     */
    class Vertex implements Comparable<Vertex> {

        private String id;
        private Vertex next;
        private Arc first;
        private int info = 0;

        /** Tipu määratud kõrgus (kasutatakse ülesandes) */
        private int height = 0;

        /** Dijkstra algoritmi jaoks vajalik minimaalne kaugus */
        private int minDistance = Integer.MAX_VALUE;

        /** Dijkstra algoritmi eelmine tipp teel */
        private Vertex predecessor = null;

        /**
         * Loob tipu koos järgmise tipu ja esimese kaare viidetega.
         * @param s tipu ID
         * @param v viide järgmisele tipule loendis
         * @param e viide esimesele kaarele
         */
        Vertex(String s, Vertex v, Arc e) {
            id = s;
            next = v;
            first = e;
        }

        /**
         * Loob tipu ainult ID alusel.
         * @param s tipu ID
         */
        Vertex(String s) {
            this(s, null, null);
        }

        @Override
        public String toString() {
            return id + " (H:" + height + ", D:" + (minDistance == Integer.MAX_VALUE ? "INF" : minDistance) + ")";
        }

        /**
         * Võrdleb tippe Dijkstra algoritmi minimaalse distantsi põhjal.
         * @param other teine tipp
         * @return võrdluse tulemus
         */
        @Override
        public int compareTo(Vertex other) {
            return Integer.compare(this.minDistance, other.minDistance);
        }
    }

    /**
     * Klass, mis esindab graafi kaart (suunatud serv).
     * Igale kaarele on määratud ID, sihttipp, allikatipp ja kaal.
     */
    class Arc {

        private String id;
        private Vertex target;
        private Arc next;
        private int info = 0;

        /** Kaare kaal */
        private int weight = 0;

        /** Kaare allikas (võib olla null) */
        private Vertex source = null;

        /**
         * Loob kaare ID, sihttipu ja järgmise kaare viitega.
         * @param s kaare ID
         * @param v sihttipp
         * @param a järgmine kaar loendis
         */
        Arc(String s, Vertex v, Arc a) {
            id = s;
            target = v;
            next = a;
        }

        /**
         * Loob kaare ID alusel.
         * @param s kaare ID
         */
        Arc(String s) {
            this(s, null, null);
        }

        /**
         * Täielik konstruktor, mida kasutab createArc.
         * @param s kaare ID
         * @param source allikatipp
         * @param target sihttipp
         * @param next järgmine kaar
         */
        Arc(String s, Vertex source, Vertex target, Arc next) {
            this.id = s;
            this.source = source;
            this.target = target;
            this.next = next;
        }

        @Override
        public String toString() {
            return id + " (" + (source != null ? source.id : "?") + "->" + target.id + ", W:" + weight + ")";
        }
    }

    /**
     * Klass graafi hoidmiseks. Sisaldab tippe ja meetodeid graafi loomiseks, otsimiseks ja analüüsimiseks.
     */
    class Graph {

        private String id;
        private Vertex first;
        private int info = 0;

        /**
         * Loob graafi koos ID ja esimese tipuga.
         * @param s graafi ID
         * @param v esimene tipp
         */
        Graph(String s, Vertex v) {
            id = s;
            first = v;
        }

        /**
         * Loob graafi ainult ID alusel.
         * @param s graafi ID
         */
        Graph(String s) {
            this(s, null);
        }

        /**
         * Leiab graafi kõige kõrgema tipu.
         * @return tipp, mille height on suurim, või null kui graaf on tühi
         */
        public Vertex findHighestVertex() {
            if (first == null) return null;

            Vertex maxHeightVertex = this.first;
            Vertex v = this.first;

            while (v != null) {
                if (v.height > maxHeightVertex.height) {
                    maxHeightVertex = v;
                }
                v = v.next;
            }

            return maxHeightVertex;
        }

        /**
         * Initsialiseerib kõik tipud Dijkstra algoritmi jaoks,
         * seades kaugused lõpmatusse ja määrates algtipule distantsiks 0.
         * @param start algtipp
         */
        public void initializePathfinding(Vertex start) {
            Vertex v = this.first;

            while (v != null) {
                v.minDistance = Integer.MAX_VALUE;
                v.predecessor = null;

                if (v == start) {
                    v.minDistance = 0;
                }

                v = v.next;
            }
        }

        /**
         * Leiab lühima tee kahe tipu vahel, kasutades Dijkstra algoritmi.
         * @param start teekonna algtipp
         * @param end   teekonna lõpptipp
         * @return list kaartest, mis moodustavad lühima tee; tühi list kui teed ei leidu
         */
        public List<Arc> findShortestPath(Vertex start, Vertex end) {
            initializePathfinding(start);

            PriorityQueue<Vertex> pq = new PriorityQueue<>();
            pq.offer(start);

            while (!pq.isEmpty()) {
                Vertex u = pq.poll();
                if (u.minDistance == Integer.MAX_VALUE) break;

                Arc currentArc = u.first;
                while (currentArc != null) {
                    Vertex v = currentArc.target;
                    int weight = currentArc.weight;

                    if (u.minDistance + weight < v.minDistance) {
                        v.minDistance = u.minDistance + weight;
                        v.predecessor = u;

                        pq.remove(v);
                        pq.add(v);
                    }
                    currentArc = currentArc.next;
                }
            }

            return reconstructArcPath(end);
        }

        /**
         * Rekonstrueerib lühima tee lõpptipu põhjal, liikudes tagasi eellaste kaupa.
         * @param end lõpptipp
         * @return kaartest koosnev tee või tühi list kui teed ei ole
         */
        public List<Arc> reconstructArcPath(Vertex end) {
            LinkedList<Arc> path = new LinkedList<>();
            Vertex current = end;

            if (end.minDistance == Integer.MAX_VALUE) {
                return Collections.emptyList();
            }

            while (current != null && current.predecessor != null) {
                Vertex predecessor = current.predecessor;
                Arc arcToAdd = null;

                Arc currentArc = predecessor.first;
                while (currentArc != null) {
                    if (currentArc.target == current &&
                            current.minDistance == predecessor.minDistance + currentArc.weight) {

                        arcToAdd = currentArc;
                        break;
                    }
                    currentArc = currentArc.next;
                }

                if (arcToAdd != null) {
                    path.addFirst(arcToAdd);
                } else {
                    return Collections.emptyList();
                }

                current = predecessor;
            }

            return path;
        }

        /**
         * Leiab tee alg- ja lõpptipu vahel, mis läheb kõigepealt läbi graafi kõrgeima tipu.
         * @param start algtipp
         * @param end   lõpptipp
         * @return kahe tee (start→maxH ja maxH→end) ühendus; tühi list kui tee ei leidu
         */
        public List<Arc> findPathThroughHighest(Vertex start, Vertex end) {

            Vertex maxH = findHighestVertex();

            if (maxH == null || start == null || end == null) {
                return Collections.emptyList();
            }

            List<Arc> path1 = findShortestPath(start, maxH);
            List<Arc> path2 = findShortestPath(maxH, end);

            if (path1.isEmpty() && start != maxH) {
                return Collections.emptyList();
            }

            if (path2.isEmpty() && maxH != end) {
                return Collections.emptyList();
            }

            List<Arc> fullPath = new ArrayList<>(path1);
            fullPath.addAll(path2);

            return fullPath;
        }

        /**
         * Otsib tipu tema ID järgi.
         * @param id otsitava tipu ID
         * @return tipp või null kui sellist ei leidu
         */
        public Vertex findVertexById(String id) {
            Vertex v = first;
            while (v != null) {
                if (v.id.equals(id)) {
                    return v;
                }
                v = v.next;
            }
            return null;
        }

        @Override
        public String toString() {
            String nl = System.getProperty("line.separator");
            StringBuffer sb = new StringBuffer(nl);
            sb.append(id);
            sb.append(nl);
            Vertex v = first;
            while (v != null) {
                sb.append(v.toString());
                sb.append(" -->");
                Arc a = v.first;
                while (a != null) {
                    sb.append(" ");
                    sb.append(a.toString());
                    sb.append(" (");
                    sb.append(v.toString());
                    sb.append("->");
                    sb.append(a.target.toString());
                    sb.append(")");
                    a = a.next;
                }
                sb.append(nl);
                v = v.next;
            }
            return sb.toString();
        }

        /**
         * Loob uue tipu ja lisab selle graafi tippude ette.
         * @param vid tipu ID
         * @return loodud tipp
         */
        public Vertex createVertex(String vid) {
            Vertex res = new Vertex(vid);
            res.next = first;
            first = res;
            return res;
        }

        /**
         * Loob uue kaare antud tipust teise tipuni.
         * @param aid kaare ID
         * @param from allikatipp
         * @param to sihttipp
         * @return loodud kaar
         */
        public Arc createArc(String aid, Vertex from, Vertex to) {
            Arc res = new Arc(aid, from, to, from.first);
            from.first = res;
            return res;
        }

        /**
         * Loob juhusliku ühendatud puu, kus igale uuele tipule lisatakse üks ühendus
         * olemasoleva tipuga.
         * @param n tippude arv
         */
        public void createRandomTree(int n) {
            if (n <= 0)
                return;
            Vertex[] varray = new Vertex[n];
            for (int i = 0; i < n; i++) {
                varray[i] = createVertex("v" + String.valueOf(n - i));
                if (i > 0) {
                    int vnr = (int) (Math.random() * i);
                    createArc("a" + varray[vnr].id + "_" + varray[i].id, varray[vnr], varray[i]);
                    createArc("a" + varray[i].id + "_" + varray[vnr].id, varray[i], varray[vnr]);
                }
            }
        }

        /**
         * Loob graafi külgnevusmaatriksi.
         * Mõjutab tippude info välju.
         * @return külgnevusmaatriks
         */
        public int[][] createAdjMatrix() {
            info = 0;
            Vertex v = first;
            while (v != null) {
                v.info = info++;
                v = v.next;
            }
            int[][] res = new int[info][info];
            v = first;
            while (v != null) {
                int i = v.info;
                Arc a = v.first;
                while (a != null) {
                    int j = a.target.info;
                    res[i][j]++;
                    a = a.next;
                }
                v = v.next;
            }
            return res;
        }

        /**
         * Loob juhusliku lihtgraafi (ilma silmuste ja mitmikaarteta).
         * Kasutab kõigepealt juhuslikku puud ning lisab ülejäänud servad.
         * @param n tippude arv
         * @param m servade arv
         * @throws IllegalArgumentException kui servade arvu ei saa moodustada
         */
        public void createRandomSimpleGraph(int n, int m) {
            if (n <= 0)
                return;
            if (n > 2500)
                throw new IllegalArgumentException("Liiga palju tippe: " + n);
            if (m < n - 1 || m > n * (n - 1) / 2)
                throw new IllegalArgumentException(
                        "Võimatu servade arv: " + m);
            first = null;
            createRandomTree(n);       // n-1 serva loodud
            Vertex[] vert = new Vertex[n];
            Vertex v = first;
            int c = 0;
            while (v != null) {
                vert[c++] = v;
                v = v.next;
            }
            int[][] connected = createAdjMatrix();
            int edgeCount = m - n + 1;  // ülejäänud servad
            while (edgeCount > 0) {
                int i = (int) (Math.random() * n);  // allikas
                int j = (int) (Math.random() * n);  // siht
                if (i == j)
                    continue;  // pole silmust
                if (connected[i][j] != 0 || connected[j][i] != 0)
                    continue;  // olemasolev serv
                Vertex vi = vert[i];
                Vertex vj = vert[j];
                createArc("a" + vi.id + "_" + vj.id, vi, vj);
                connected[i][j] = 1;
                createArc("a" + vj.id + "_" + vi.id, vj, vi);
                connected[j][i] = 1;
                edgeCount--;
            }
        }
    }
}
