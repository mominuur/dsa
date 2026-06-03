package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Finds the Minimum Spanning Tree (MST) of a connected, undirected, weighted graph.
 * This implementation uses Prim's algorithm, which is a greedy algorithm that finds a
 * minimum spanning tree by growing the tree one edge at a time.
 */
public class _7_MSTPrims {

    // A helper class to represent a node in the adjacency list.
    // It stores the destination vertex and the weight of the edge.
    record Node(int vertex, int weight) implements Comparable<Node> {
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    // A helper class to represent an edge in the resulting MST.
    record MSTEdge(int source, int destination, int weight) {}

    /**
     * Calculates the Minimum Spanning Tree (MST) using Prim's algorithm.
     *
     * @param V   The number of vertices in the graph.
     * @param adj An adjacency list representation of the graph.
     * @return A list of edges that form the MST.
     */
    public List<MSTEdge> findMST(int V, List<List<Node>> adj) {
        int[] parent = new int[V]; // To store constructed MST
        int[] key = new int[V];    // Key values used to pick minimum weight edge
        boolean[] mstSet = new boolean[V]; // To represent set of vertices included in MST

        for (int i = 0; i < V; i++) {
            key[i] = Integer.MAX_VALUE;
            mstSet[i] = false;
            parent[i] = -1;
        }

        // Use a priority queue to efficiently find the minimum key vertex.
        PriorityQueue<Node> pq = new PriorityQueue<>();

        key[0] = 0; // Start with the first vertex
        pq.add(new Node(0, 0));

        while (!pq.isEmpty()) {
            int u = pq.poll().vertex();
            mstSet[u] = true;

            for (Node neighbor : adj.get(u)) {
                int v = neighbor.vertex();
                int weight = neighbor.weight();

                if (!mstSet[v] && weight < key[v]) {
                    parent[v] = u;
                    key[v] = weight;
                    pq.add(new Node(v, key[v]));
                }
            }
        }

        List<MSTEdge> mstEdges = new ArrayList<>();
        for (int i = 1; i < V; i++) {
            mstEdges.add(new MSTEdge(parent[i], i, key[i]));
        }
        return mstEdges;
    }

    public static void main(String[] args) {
        int V = 5;
        List<List<Node>> adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        // Example graph (undirected)
        adj.get(0).add(new Node(1, 2)); adj.get(1).add(new Node(0, 2));
        adj.get(0).add(new Node(3, 6)); adj.get(3).add(new Node(0, 6));
        adj.get(1).add(new Node(2, 3)); adj.get(2).add(new Node(1, 3));
        adj.get(1).add(new Node(3, 8)); adj.get(3).add(new Node(1, 8));
        adj.get(1).add(new Node(4, 5)); adj.get(4).add(new Node(1, 5));
        adj.get(2).add(new Node(4, 7)); adj.get(4).add(new Node(2, 7));

        _7_MSTPrims prims = new _7_MSTPrims();
        List<MSTEdge> mst = prims.findMST(V, adj);

        System.out.println("Minimum Spanning Tree (Prim's Algorithm):");
        int totalWeight = 0;
        for (MSTEdge edge : mst) {
            System.out.println("Edge: " + edge.source() + " - " + edge.destination() + " | Weight: " + edge.weight());
            totalWeight += edge.weight();
        }
        System.out.println("Total MST Weight: " + totalWeight);
        // Expected total weight: 16
    }
}