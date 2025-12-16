import java.util.*;

//inisiasi dan populasi edge (node dan jaraknya)
public class Data {
    public static Map<Integer, List<Edge>> graph = new HashMap<>();
    public static Map<String, Integer> nameToNode = new HashMap<>();
    public static Map<Integer, String> nodeToName = new HashMap<>();

    private static void addNode(int id, String name) {
        nameToNode.put(name.toUpperCase(), id);
        nodeToName.put(id, name);
    }

    private static void addEdge(int a, int b, int w) {
        graph.computeIfAbsent(a, k -> new ArrayList<>()).add(new Edge(b, w));
        graph.computeIfAbsent(b, k -> new ArrayList<>()).add(new Edge(a, w));
    }

    public static void init() {

        addNode(1, "NODE1");
        addNode(2, "NODE2");
        addNode(3, "NODE3");
        addNode(4, "NODE4");
        addNode(5, "NODE5");
        addNode(6, "NODE6");
        addNode(7, "NODE7");
        addNode(8, "NODE8");
        addNode(9, "NODE9");
        addNode(10, "NODE10");
        addNode(11, "NODE11");
        addNode(12, "NODE12"); 

        addNode(13, "GERDEP");
        addNode(14, "REKTOR");
        addNode(15, "FP");
        addNode(16, "FMIPA");
        addNode(17, "FK");
        addNode(18, "FPSI");
        addNode(19, "FKIP");
        addNode(20, "FH");
        addNode(21, "GERSAM");
        addNode(22, "GERBEL");
        addNode(23, "FIB");
        addNode(24, "FSRD");
        addNode(25, "FT");
        addNode(26, "FEB");
        addNode(27, "FISIP");

        addEdge(1, 2, 125);
        addEdge(1, 12, 100);
        addEdge(2, 3, 125);
        addEdge(3, 4, 50);
        addEdge(3, 5, 290);
        addEdge(5, 6, 105);
        addEdge(5, 7, 120);
        addEdge(7, 8, 180);
        addEdge(7, 9, 240);
        addEdge(9, 10, 220);
        addEdge(9, 11, 150);
        addEdge(10, 12, 260);
        addEdge(11, 12, 140);

        // GERDEP (13)
        addEdge(1, 13, 370);

        // REKTOR (14)
        addEdge(1, 14, 20);  

        // FP (15)
        addEdge(2, 15, 170);

        // FMIPA (16)
        addEdge(4, 16, 100);

        // FK (17)
        addEdge(6, 17, 315);
        addEdge(4, 17, 275);

        // FPSI (18)
        addEdge(6, 18, 135);

        // FKIP (19)
        addEdge(8, 19, 165);
        addEdge(22, 19, 370);

        // FH (20)
        addEdge(8, 20, 100);
        addEdge(9, 20, 300);
        addEdge(27, 20, 75);

        // GERSAM (21)
        addEdge(20, 21, 70);

        // GERBEL (22)
        addEdge(5, 22, 390);

        // FIB (23)
        addEdge(11, 23, 100);
        addEdge(12, 23, 125);

        // FSRD (24)
        addEdge(10, 24, 60);

        // FT (25)
        addEdge(10, 25, 340);
        addEdge(12, 25, 200);

        // FEB (26)
        addEdge(10, 26, 170);

        // FISIP (27)
        addEdge(26, 27, 275);
    }
}
