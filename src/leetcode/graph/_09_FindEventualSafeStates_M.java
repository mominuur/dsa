package leetcode.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * LeetCode 802: Find Eventual Safe States
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/find-eventual-safe-states/">Problem Link</a>
 * <p>
 * A directed graph has n nodes, labeled from 0 to n - 1. The graph is given as an adjacency list,
 * where graph[i] is a list of all nodes that can be visited from node i.
 * <p>
 * A node is a "terminal node" if it has no outgoing edges.
 * A node is a "safe node" if every possible path starting from that node eventually leads to a terminal node.
 * <p>
 * Return an array containing all the safe nodes of the graph, sorted in ascending order.
 */
public class _09_FindEventualSafeStates_M {

    // State constants for DFS traversal
    private static final int UNVISITED = 0; // Node has not been visited yet.
    private static final int VISITING = 1;  // Node is currently in the recursion stack (being explored).
    private static final int SAFE = 2;      // Node has been fully explored and is confirmed to be safe.
    private static final int UNSAFE = 3;    // Node has been fully explored and is confirmed to be unsafe.

    /**
     * Finds all safe nodes in a directed graph using DFS and 3-state coloring.
     * A node is safe if it's not part of a cycle and cannot reach a cycle.
     *
     * @param graph The adjacency list representation of the graph.
     * @return A sorted list of all safe nodes.
     */
    public List<Integer> eventualSafeNodes(int[][] graph) {
        if (graph == null || graph.length == 0) {
            return new ArrayList<>();
        }

        int n = graph.length;
        int[] states = new int[n]; // 0: UNVISITED, 1: VISITING, 2: SAFE, 3: UNSAFE

        // We iterate through each node and perform a DFS if it hasn't been visited yet.
        for (int i = 0; i < n; i++) {
            if (states[i] == UNVISITED) {
                isSafe(i, graph, states);
            }
        }

        // Collect all nodes that were marked as SAFE.
        List<Integer> safeNodes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (states[i] == SAFE) {
                safeNodes.add(i);
            }
        }
        // The problem requires the result to be sorted.
        // Since we iterate from 0 to n-1, the list will naturally be sorted.
        return safeNodes;
    }

    /**
     * A recursive DFS function to determine if a node is safe.
     *
     * @param node   The current node to check.
     * @param graph  The graph.
     * @param states The array tracking the state of each node.
     * @return true if the node is safe, false otherwise.
     */
    private boolean isSafe(int node, int[][] graph, int[] states) {
        // If we have already determined the state of this node, return the result.
        if (states[node] != UNVISITED) {
            // A node is safe only if its state is SAFE.
            // If it's VISITING (cycle) or UNSAFE, it's not safe.

            /*
             We are currently exploring the path that started from this node.
             It's in our current "call stack" for the DFS. If we are exploring from a node A,
             and we encounter a neighbor B that is already in the VISITING state,
             it means we've found a back-edge. We've looped back to a node that's an ancestor
             in the current exploration path. This is a cycle!
             Any node in this state is part of a cycle and is therefore UNSAFE.
             */
            return states[node] == SAFE;
        }

        // Mark the current node as VISITING to detect back edges (cycles).
        states[node] = VISITING;

        // Explore all neighbors.
        for (int neighbor : graph[node]) {
            // If any path from the current node leads to an unsafe node, this node is also unsafe.
            if (!isSafe(neighbor, graph, states)) {
                // Mark as UNSAFE and backtrack.
                states[node] = UNSAFE;
                return false;
            }
        }

        // If all paths from this node lead to safe nodes, this node is also safe.
        states[node] = SAFE;
        return true;
    }

    // --- Alternative 3-State DFS Solution ---

    // State constants for the 3-state DFS traversal
    private static final int UNKNOWN = 0;  // Node has not been processed yet.
    private static final int VISITING_3_STATE = 1; // Node is in the current recursion stack.
    private static final int SAFE_3_STATE = 2;     // Node is confirmed to be safe.

    /**
     * Finds all safe nodes using a 3-state DFS.
     * States: 0 (UNKNOWN), 1 (VISITING), 2 (SAFE).
     * An unsafe node is one that is part of a cycle or can reach one.
     * After DFS, nodes that are not marked SAFE are considered unsafe.
     *
     * @param graph The adjacency list representation of the graph.
     * @return A sorted list of all safe nodes.
     */
    public List<Integer> eventualSafeNodes_3_state(int[][] graph) {
        if (graph == null || graph.length == 0) {
            return Collections.emptyList();
        }

        int n = graph.length;
        int[] states = new int[n]; // 0: UNKNOWN, 1: VISITING, 2: SAFE

        for (int i = 0; i < n; i++) {
            isSafe_3_state(i, graph, states);
        }

        List<Integer> safeNodes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (states[i] == SAFE_3_STATE) {
                safeNodes.add(i);
            }
        }
        return safeNodes;
    }

    /**
     * A recursive DFS function to determine if a node is safe using 3 states.
     *
     * @param node   The current node to check.
     * @param graph  The graph.
     * @param states The array tracking the state of each node.
     * @return true if the node is safe, false otherwise.
     */
    private boolean isSafe_3_state(int node, int[][] graph, int[] states) {
        if (states[node] != UNKNOWN) {
            // If VISITING, we found a cycle. If SAFE, we already know the result.
            return states[node] == SAFE_3_STATE;
        }

        states[node] = VISITING_3_STATE;
        for (int neighbor : graph[node]) {
            if (!isSafe_3_state(neighbor, graph, states)) {
                return false; // This node can reach an unsafe node, so it's also unsafe.
            }
        }

        states[node] = SAFE_3_STATE;
        return true;
    }

    public static void main(String[] args) {
        _09_FindEventualSafeStates_M solution = new _09_FindEventualSafeStates_M();

        int[][] graph1 = {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        System.out.println("Safe nodes for graph 1: " + solution.eventualSafeNodes(graph1));
        // Expected: [2, 4, 5, 6]

        int[][] graph2 = {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}};
        System.out.println("Safe nodes for graph 2: " + solution.eventualSafeNodes(graph2));
        // Expected: [4]

        System.out.println("\n--- Using 3-State DFS ---");
        System.out.println("Safe nodes for graph 1: " + solution.eventualSafeNodes_3_state(graph1));
        // Expected: [2, 4, 5, 6]

        System.out.println("Safe nodes for graph 2: " + solution.eventualSafeNodes_3_state(graph2));
        // Expected: [4]
    }
}