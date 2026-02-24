import java.util.*;

class Graph {
    private Map<Integer, List<Integer>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addNode(int v) {
        adjList.putIfAbsent(v, new ArrayList<>());
        for (int node : adjList.keySet()) {
            if (node != v) {
                addEdge(node, v);
            }
        }
    }

    public void printGraph() {
        for (int node : adjList.keySet()) {
            System.out.println(node + " -> " + adjList.get(node));
        }
    }

    public void addEdge(int u, int v) {
        if (!adjList.containsKey(u) || !adjList.containsKey(v)) {
            System.out.println("Error: Node missing. Use addNode() first.");
            return;
        }

        if (!adjList.get(u).contains(v)) adjList.get(u).add(v);
        if (!adjList.get(v).contains(u)) adjList.get(v).add(u);
    }

    public boolean isConnected(int v, int u) {
        return adjList.containsKey(v) && adjList.get(v).contains(u);
    }

    public static void main(String[] args) {
        Graph g = new Graph();

        g.addNode(1);
        g.addNode(2);
        g.addNode(3);

        g.addEdge(1, 3);

        g.printGraph();

        System.out.println("1 connected to 3? " + g.isConnected(1, 3));
    }
}
