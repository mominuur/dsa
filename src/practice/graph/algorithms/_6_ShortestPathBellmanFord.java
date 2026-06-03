package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Finds the shortest path from a source vertex to all other vertices in a weighted graph.
 * This implementation uses the Bellman-Ford algorithm, which can handle negative edge weights
 * and detect negative weight cycles.
 */
public class _6_ShortestPathBellmanFord {


    //A helper class to represent a directed edge in the graph.
    record Edge(int source, int destination, int weight) {}

    /**
     * Calculates the shortest path from a source vertex to all other vertices
     * using the Bellman-Ford algorithm.
     *
     * @param V      The number of vertices in the graph.
     * @param edges  A list of all edges in the graph.
     * @param source The source vertex (from 0 to V-1).
     * @return An array where the value at index i is the shortest distance from the source to vertex i.
     *         Returns null if a negative weight cycle is detected.
     *         Unreachable vertices will have a value of -1.
     */
    public int[] findShortestPath(int V, List<Edge> edges, int source) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // Step 1: Relax all edges V-1 times.
        // A simple shortest path from source to any other vertex can have at most V-1 edges.
        for (int i = 1; i < V; i++) {
            for (Edge edge : edges) {
                int u = edge.source;
                int v = edge.destination;
                int weight = edge.weight;

                // If the source vertex is reachable and a shorter path is found
                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                }
            }
        }

        // Step 2: Check for negative-weight cycles.
        // If we can still relax an edge, it means a negative cycle exists.
        for (Edge edge : edges) {
            int u = edge.source;
            int v = edge.destination;
            int weight = edge.weight;

            if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                System.out.println("Graph contains a negative weight cycle!");
                // Shortest paths are not well-defined in the presence of a negative cycle.
                return null;
            }
        }

        // Convert unreachable vertices (still Integer.MAX_VALUE) to -1 for clarity
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                dist[i] = -1;
            }
        }

        return dist;
    }

    public static void main(String[] args) {
        int V = 5;
        List<Edge> edges = new ArrayList<>();

        // Example graph with a negative edge weight
        edges.add(new Edge(0, 1, -1));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(1, 4, 2));
        edges.add(new Edge(3, 2, 5));
        edges.add(new Edge(3, 1, 1));
        edges.add(new Edge(4, 3, -3));

        _6_ShortestPathBellmanFord bellmanFord = new _6_ShortestPathBellmanFord();
        int source = 0;
        int[] distances = bellmanFord.findShortestPath(V, edges, source);

        if (distances != null) {
            System.out.println("Shortest distances from source vertex " + source + " (Bellman-Ford):");
            for (int i = 0; i < V; i++) {
                System.out.println("Vertex " + i + ": " + distances[i]);
            }
        }
        // Expected output:
        // Vertex 0: 0
        // Vertex 1: -1
        // Vertex 2: 2
        // Vertex 3: -2
        // Vertex 4: 1
    }
}