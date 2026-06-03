package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;


/**
 * Finds the shortest path from a source vertex to all other vertices in a weighted graph
 * with non-negative edge weights. This implementation uses Dijkstra's algorithm with a Priority Queue.
 */
public class _5_ShortestPathWeightedDijkstra {

    /**
     * A helper class to represent a node in the graph for the priority queue.
     * It stores the vertex and its distance from the source.
     * It implements Comparable to allow the PriorityQueue to sort based on distance.
     */
    static class Node implements Comparable<Node> {
        int vertex;
        int distance;

        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    /**
     * Calculates the shortest path from a source vertex to all other vertices
     * in a weighted graph using Dijkstra's algorithm.
     *
     * @param V      The number of vertices in the graph.
     * @param adj    The adjacency list, where each entry is a list of Nodes (vertex, weight).
     * @param source The source vertex (from 0 to V-1).
     * @return An array where the value at index i is the shortest distance from the source to vertex i.
     *         Unreachable vertices will have a value of -1.
     */
    public int[] findShortestPath(int V, List<List<Node>> adj, int source) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Min-heap to store vertices that are being processed
        PriorityQueue<Node> pq = new PriorityQueue<>();

        // Distance from source to itself is always 0
        dist[source] = 0;
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {
            // Get the vertex with the smallest distance from the priority queue
            Node currentNode = pq.poll();
            int u = currentNode.vertex;

            // Iterate through all adjacent vertices of the dequeued vertex u
            for (Node neighborNode : adj.get(u)) {
                int v = neighborNode.vertex;
                int weight = neighborNode.distance;

                // If there is a shorter path to v through u
                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.add(new Node(v, dist[v]));
                }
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
        List<List<Node>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Example weighted graph
        adj.get(0).add(new Node(1, 2));
        adj.get(0).add(new Node(3, 1));
        adj.get(1).add(new Node(0, 2));
        adj.get(1).add(new Node(2, 4));
        adj.get(1).add(new Node(4, 5));
        adj.get(2).add(new Node(1, 4));
        adj.get(2).add(new Node(4, 1));
        adj.get(3).add(new Node(0, 1));
        adj.get(4).add(new Node(1, 5));
        adj.get(4).add(new Node(2, 1));

        _5_ShortestPathWeightedDijkstra dijkstra = new _5_ShortestPathWeightedDijkstra();
        int source = 0;
        int[] distances = dijkstra.findShortestPath(V, adj, source);

        System.out.println("Shortest distances from source vertex " + source + " (Dijkstra's):");
        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + ": " + distances[i]);
        }
        // Expected output:
        // Vertex 0: 0
        // Vertex 1: 2
        // Vertex 2: 5
        // Vertex 3: 1
        // Vertex 4: 6
    }
}