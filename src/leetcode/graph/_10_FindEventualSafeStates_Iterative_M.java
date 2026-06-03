package leetcode.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 802: Find Eventual Safe States (Iterative Approach)
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/find-eventual-safe-states/">Problem Link</a>
 * <p>
 * This class provides an alternative, iterative solution using a topological sort
 * on the graph's transpose (reversed graph). A node is safe if it's not part of a cycle
 * and cannot reach a cycle.
 */
public class _10_FindEventualSafeStates_Iterative_M {

    /**
     * Finds all safe nodes by reversing the graph and performing a topological sort.
     * <p>
     * The insight is that a node is safe if all its outgoing paths lead to terminal nodes.
     * This is equivalent to starting from terminal nodes (out-degree 0) and working
     * backwards. If a node 'u' only points to nodes that are already proven to be safe,
     * then 'u' is also safe.
     *
     * @param graph The adjacency list representation of the graph.
     * @return A sorted list of all safe nodes.
     */
    public List<Integer> eventualSafeNodes(int[][] graph) {
        if (graph == null || graph.length == 0) {
            return new ArrayList<>();
        }

        int n = graph.length;

        // Step 1: Build the reversed graph and calculate original out-degrees.
        List<List<Integer>> reversedAdj = new ArrayList<>(n);
        int[] outDegree = new int[n];

        for (int i = 0; i < n; i++) {
            reversedAdj.add(new ArrayList<>());
        }

        for (int u = 0; u < n; u++) {
            outDegree[u] = graph[u].length;
            for (int v : graph[u]) {
                // For an original edge u -> v, add a reversed edge v -> u.
                reversedAdj.get(v).add(u);
            }
        }

        // Step 2: Initialize queue with terminal nodes (original out-degree is 0).
        // These are the initial set of safe nodes.
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (outDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 3: Process nodes and work backwards through the reversed graph.
        List<Integer> safeNodes = new ArrayList<>();
        while (!queue.isEmpty()) {
            int v = queue.poll(); // 'v' is a confirmed safe node.
            safeNodes.add(v);

            // Check all nodes 'u' that had an edge to 'v' in the original graph.
            for (int u : reversedAdj.get(v)) {
                // We have confirmed one of u's outgoing paths leads to a safe node.
                outDegree[u]--;
                // If all of 'u's outgoing paths now lead to safe nodes, 'u' is also safe.
                if (outDegree[u] == 0) {
                    queue.offer(u);
                }
            }
        }

        // Step 4: Sort the result as required by the problem.
        Collections.sort(safeNodes);
        return safeNodes;
    }

    public static void main(String[] args) {
        _10_FindEventualSafeStates_Iterative_M solution = new _10_FindEventualSafeStates_Iterative_M();

        int[][] graph1 = {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        System.out.println("Safe nodes for graph 1: " + solution.eventualSafeNodes(graph1));
        // Expected: [2, 4, 5, 6]

        int[][] graph2 = {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}};
        System.out.println("Safe nodes for graph 2: " + solution.eventualSafeNodes(graph2));
        // Expected: [4]
    }
}