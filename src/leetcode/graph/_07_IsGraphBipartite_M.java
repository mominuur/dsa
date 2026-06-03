package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 785: Is Graph Bipartite?
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/is-graph-bipartite/">Problem Link</a>
 * <p>
 * There is an undirected graph with n nodes, where each node is numbered between 0 and n - 1.
 * You are given a 2D array graph, where graph[u] is an array of nodes that node u is adjacent to.
 * <p>
 * A graph is bipartite if the nodes can be partitioned into two independent sets, A and B,
 * such that every edge in the graph connects a node in set A and a node in set B.
 * <p>
 * Return true if and only if it is bipartite.
 */
public class _07_IsGraphBipartite_M {

    /**
     * Determines if a graph is bipartite using Breadth-First Search (BFS) and a 2-coloring approach.
     *
     * @param graph An adjacency list representation of the graph.
     * @return true if the graph is bipartite, false otherwise.
     */
    public boolean isBipartite(int[][] graph) {
        if (graph == null || graph.length == 0) {
            return true; // An empty graph is considered bipartite.
        }

        int n = graph.length;
        // colors[i] = 0: node i is not yet colored/visited.
        // colors[i] = 1: node i is colored with color 1.
        // colors[i] = -1: node i is colored with color -1.
        int[] colors = new int[n];

        // The graph might be disconnected, so we must iterate through all nodes.
        for (int i = 0; i < n; i++) {
            // If the node is already colored, it has been visited as part of another component's traversal.
            if (colors[i] != 0) {
                continue;
            }

            // Start BFS for a new component.
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            colors[i] = 1; // Start by coloring the first node with color 1.

            while (!queue.isEmpty()) {
                int u = queue.poll();

                // Check all neighbors of the current node.
                for (int v : graph[u]) {
                    if (colors[v] == 0) {
                        // If the neighbor is not colored, color it with the opposite color.
                        colors[v] = -colors[u];
                        queue.offer(v);
                    } else if (colors[v] == colors[u]) {
                        // If the neighbor has the same color, we have a conflict.
                        // This means there is an edge between two nodes of the same set.
                        return false;
                    }
                    // If colors[v] == -colors[u], it's already correctly colored, so we do nothing.
                }
            }
        }

        // If we successfully color all components without conflict, the graph is bipartite.
        return true;
    }

    public static void main(String[] args) {
        _07_IsGraphBipartite_M solution = new _07_IsGraphBipartite_M();

        // Example 1: Bipartite graph (a simple square)
        // Sets: {0, 2} and {1, 3}
        // 0 -- 1
        // |    |
        // 3 -- 2
        int[][] graph1 = {{1, 3}, {0, 2}, {1, 3}, {0, 2}};
        System.out.println("Graph 1 is bipartite: " + solution.isBipartite(graph1)); // Expected: true

        // Example 2: Non-bipartite graph (contains an odd-length cycle, e.g., 0-1-2-0)
        int[][] graph2 = {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};
        System.out.println("Graph 2 is bipartite: " + solution.isBipartite(graph2)); // Expected: false

        // Example 3: Disconnected graph, but still bipartite
        // Component 1: 0 -- 1
        // Component 2: 2 -- 3
        int[][] graph3 = {{1}, {0}, {3}, {2}};
        System.out.println("Graph 3 is bipartite: " + solution.isBipartite(graph3)); // Expected: true
    }
}