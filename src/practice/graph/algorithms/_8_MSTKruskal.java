package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Finds the Minimum Spanning Tree (MST) of a connected, undirected, weighted graph.
 * This implementation uses Kruskal's algorithm, which is a greedy algorithm that finds an
 * MST by sorting all edges by weight and adding them to the MST if they don't form a cycle.
 */
public class _8_MSTKruskal {

    // A helper class to represent a weighted, undirected edge.
    record Edge(int source, int destination, int weight) implements Comparable<Edge> {
        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    // A helper class for the Disjoint Set Union (DSU) or Union-Find data structure.
    static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        // Find the representative of the set containing element i (with path compression).
        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]); // Path compression
        }

        // Union of two sets by rank.
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    /**
     * Calculates the Minimum Spanning Tree (MST) using Kruskal's algorithm.
     *
     * @param V     The number of vertices in the graph.
     * @param edges A list of all edges in the graph.
     * @return A list of edges that form the MST.
     */
    public List<Edge> findMST(int V, List<Edge> edges) {
        List<Edge> mst = new ArrayList<>();
        Collections.sort(edges); // Sort edges by weight

        DSU dsu = new DSU(V);

        for (Edge edge : edges) {
            if (dsu.find(edge.source()) != dsu.find(edge.destination())) {
                mst.add(edge);
                dsu.union(edge.source(), edge.destination());
            }
        }
        return mst;
    }

    public static void main(String[] args) {
        int V = 4;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        _8_MSTKruskal Kruskal = new _8_MSTKruskal();
        List<Edge> mst = Kruskal.findMST(V, edges);

        System.out.println("Minimum Spanning Tree (Kruskal's Algorithm):");
        int totalWeight = 0;
        for (Edge edge : mst) {
            System.out.println("Edge: " + edge.source() + " - " + edge.destination() + " | Weight: " + edge.weight());
            totalWeight += edge.weight();
        }
        System.out.println("Total MST Weight: " + totalWeight);
        // Expected total weight: 19
    }
}