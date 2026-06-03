package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds the shortest paths between all pairs of vertices in a weighted directed graph.
 * This implementation uses the Floyd-Warshall algorithm. It can handle negative edge weights,
 * but it will detect and report if a negative-weight cycle exists.
 */
public class _7_AllPairsShortestPathFloydWarshall {

    // Using a large number to represent infinity.
    // Using Integer.MAX_VALUE can lead to overflow when adding weights.
    private static final int INF = Integer.MAX_VALUE;

    // A helper class to represent a directed edge in the graph.
    record Edge(int source, int destination, int weight) {}

    /**
     * Calculates the shortest paths between all pairs of vertices using the Floyd-Warshall algorithm.
     *
     * @param V     The number of vertices in the graph.
     * @param edges A list of all edges in the graph.
     * @return A 2D array where dist[i][j] is the shortest distance from vertex i to vertex j.
     *         Returns null if a negative-weight cycle is detected.
     *         Unreachable pairs will have a value of INF.
     */
    public int[][] findAllPairsShortestPath(int V, List<Edge> edges) {
        int[][] dist = new int[V][V];

        // Step 1: Initialize the distance matrix.
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                } else {
                    dist[i][j] = INF;
                }
            }
        }

        // Set initial weights for direct edges.
        for (Edge edge : edges) {
            dist[edge.source][edge.destination] = edge.weight;
        }

        // Step 2: Main Floyd-Warshall algorithm.
        // The three loops iterate through all vertices 'k' as potential intermediate nodes
        // for every possible pair of source 'i' and destination 'j' vertices.
        // This process systematically checks if going from 'i' to 'j' via 'k' creates a shorter path.
        for (int k = 0; k < V; k++) {
            // For each pair of source (i) and destination (j)
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    // If vertex k is on the shortest path from i to j, then update the value of dist[i][j].
                    // Check for INF to avoid overflow and incorrect path calculations.
                    if (dist[i][k] != INF && dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        // Step 3: Check for negative-weight cycles.
        // If the distance from any vertex to itself becomes negative, a negative cycle is present.
        for (int i = 0; i < V; i++) {
            if (dist[i][i] < 0) {
                System.out.println("Graph contains a negative-weight cycle!");
                return null;
            }
        }

        return dist;
    }

    public static void main(String[] args) {
        int V = 4;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 5));
        edges.add(new Edge(0, 3, 10));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(2, 3, 1));

        _7_AllPairsShortestPathFloydWarshall floydWarshall = new _7_AllPairsShortestPathFloydWarshall();
        int[][] distances = floydWarshall.findAllPairsShortestPath(V, edges);

        if (distances != null) {
            System.out.println("Shortest distances between all pairs of vertices (Floyd-Warshall):");
            System.out.println("(INF indicates no path)");

            // Print header
            System.out.print(" \t");
            for (int i = 0; i < V; i++) {
                System.out.print(i + "\t");
            }
            System.out.println();
            System.out.println("---------------------------------");

            for (int i = 0; i < V; i++) {
                System.out.print(i + "|\t");
                for (int j = 0; j < V; j++) {
                    if (distances[i][j] == INF) {
                        System.out.print("INF\t");
                    } else {
                        System.out.print(distances[i][j] + "\t");
                    }
                }
                System.out.println();
            }
        }
    }
}