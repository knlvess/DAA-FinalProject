import java.util.*;


//class Edge yang berisi node dan jarak
class Edge {
    int node, weight;
    Edge(int t, int w) {
        node = t;
        weight = w;
    }
}

//algorima djikstra
public class Dijkstra {
    private final Map<Integer, List<Edge>> graph;
    private final Map<Integer, String> nodeName;

    public Dijkstra(Map<Integer, List<Edge>> graph,
                    Map<Integer, String> nodeName) {
        this.graph = graph;
        this.nodeName = nodeName;
    }

    //algoritma untuk mencari shortestPath atau jarak terpendek
    public void shortestPath(int start, int end) {
        Map<Integer, Integer> distance = new HashMap<>();
        Map<Integer, Integer> previous = new HashMap<>();

        for (int n : graph.keySet())
            distance.put(n, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        distance.put(start, 0);
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] currentNode = pq.poll();
            int u = currentNode[0];

            for (Edge edge : graph.getOrDefault(u, new ArrayList<>())) {
                int newDistance = distance.get(u) + edge.weight;
                if (newDistance < distance.get(edge.node)) {
                    distance.put(edge.node, newDistance);
                    previous.put(edge.node, u);
                    pq.add(new int[]{edge.node, newDistance});
                }
            }
        }
        printPath(start, end, previous, distance);
    }

    //print path yang disimpan
    private void printPath(int start, int end,
                           Map<Integer, Integer> previous,
                           Map<Integer, Integer> distance) {

        List<Integer> path = new ArrayList<>();
        for (Integer at = end; at != null; at = previous.get(at)) {
            path.add(at);
            if (at == start) break;
        }
        Collections.reverse(path);

        String startNode = nodeName.getOrDefault(path.get(0), String.valueOf(path.get(0)));
        String endNode = nodeName.getOrDefault(path.get(path.size() - 1), String.valueOf(path.get(path.size() - 1)));
        System.out.println("------------------------------------------------------------------");
        System.out.println("SHORTEST PATH FOUND (" + startNode + " TO " + endNode + ")");
        for (int i = 0; i < path.size(); i++) {
            int n = path.get(i);
            System.out.print(nodeName.getOrDefault(n, String.valueOf(n)));
            if (i < path.size() - 1) System.out.print(" - ");
        }
        System.out.println("\nTotal Distance: " + distance.get(end) + " m");
        System.out.println("------------------------------------------------------------------");
    }
}
