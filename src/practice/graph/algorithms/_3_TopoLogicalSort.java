package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 * Implements Topological Sort for a Directed Acyclic Graph (DAG) using Kahn's algorithm (_1_BFS-based).
 */
public class _3_TopoLogicalSort {

    /**
     * Performs a topological sort using Kahn's Algorithm (_1_BFS-based).
     *
     * @param V   The number of vertices in the graph.
     * @param adj The adjacency list representation of the graph.
     * @return A list of vertices in topological order. If the graph has a cycle,
     *         an empty list is returned.
     */
    public List<Integer> topoSortKahn(int V, List<List<Integer>> adj) {
        // 1. Calculate in-degrees for all vertices
        int[] inDegree = new int[V];
        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                inDegree[neighbor]++;
            }
        }

        // 2. Initialize a queue with all vertices having an in-degree of 0
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> topoOrder = new ArrayList<>();
        int count = 0; // To count visited nodes for cycle detection

        // 3. Process the queue
        while (!queue.isEmpty()) {
            int u = queue.poll();
            topoOrder.add(u);
            count++;

            // Reduce in-degree for all neighbors of the dequeued vertex
            for (int v : adj.get(u)) {
                inDegree[v]--;
                // If in-degree becomes 0, add it to the queue
                if (inDegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        // 4. Check for cycles: If count doesn't match V, there's a cycle.
        if (count != V) {
            // System.out.println("Graph contains a cycle! Topological sort not possible.");
            return new ArrayList<>(); // Or throw an exception
        }

        return topoOrder;
    }

    /**
     * Performs a topological sort using a _2_DFS-based algorithm.
     *
     * @param V   The number of vertices in the graph.
     * @param adj The adjacency list representation of the graph.
     * @return A list of vertices in topological order. If the graph has a cycle,
     *         an empty list is returned.
     */
    public List<Integer> topoSortDFS(int V, List<List<Integer>> adj) {
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[V];
        boolean[] recursionStack = new boolean[V]; // For cycle detection

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                // If dfsUtil returns true, a cycle was found
                if (dfsUtil(i, visited, recursionStack, adj, stack)) {
                    System.out.println("Cycle found not topological order ");
                    return new ArrayList<>(); // Cycle detected, return empty list
                }
            }
        }

        List<Integer> topoOrder = new ArrayList<>();
        while (!stack.isEmpty()) {
            topoOrder.add(stack.pop());
        }
        return topoOrder;
    }

    /**
     * Recursive helper function for _2_DFS-based topological sort.
     *
     * @return true if a cycle is detected, false otherwise.
     */
    private boolean dfsUtil(int u, boolean[] visited, boolean[] recursionStack, List<List<Integer>> adj, Stack<Integer> stack) {
        visited[u] = true;
        recursionStack[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfsUtil(v, visited, recursionStack, adj, stack)) {
                    return true; // Propagate cycle detection
                }
            } else if (recursionStack[v]) {
                return true; // Cycle detected (back edge)
            }
        }

        // Backtrack: remove the vertex from the recursion stack
        recursionStack[u] = false;
        // Push current vertex to stack which stores result
        stack.push(u);

        return false; // No cycle found in this path
    }

    public static void main(String[] args) {
        _3_TopoLogicalSort sorter = new _3_TopoLogicalSort();

        // --- Example 1: A Directed Acyclic Graph (DAG) ---
        System.out.println("--- Example 1: Sorting a DAG ---");
        int V_dag = 6;
        List<List<Integer>> adj_dag = new ArrayList<>();
        for (int i = 0; i < V_dag; i++) {
            adj_dag.add(new ArrayList<>());
        }

        // Adding edges to the graph
        // 5 -> 2
        // 5 -> 0
        // 4 -> 0
        // 4 -> 1
        // 2 -> 3
        // 3 -> 1
        adj_dag.get(5).add(2);
        adj_dag.get(5).add(0);
        adj_dag.get(4).add(0);
        adj_dag.get(4).add(1);
        adj_dag.get(2).add(3);
        adj_dag.get(3).add(1);

        // Using Kahn's (_1_BFS)
        List<Integer> result_dag_kahn = sorter.topoSortKahn(V_dag, adj_dag);
        if (!result_dag_kahn.isEmpty()) {
            System.out.println("Topological Sort (Kahn's/_1_BFS): " + result_dag_kahn);
        }

        // Using _2_DFS
        List<Integer> result_dag_dfs = sorter.topoSortDFS(V_dag, adj_dag);
        if (!result_dag_dfs.isEmpty()) {
            System.out.println("Topological Sort (_2_DFS):        " + result_dag_dfs);
        }
        System.out.println();

        // --- Example 2: A Graph with a Cycle ---
        System.out.println("--- Example 2: Attempting to sort a graph with a cycle ---");
        int V_cycle = 4;
        List<List<Integer>> adj_cycle = new ArrayList<>();
        for (int i = 0; i < V_cycle; i++) {
            adj_cycle.add(new ArrayList<>());
        }

        // Adding edges to create a cycle: 1 -> 2 -> 3 -> 1
        adj_cycle.get(0).add(1);
        adj_cycle.get(1).add(2);
        adj_cycle.get(2).add(3);
        adj_cycle.get(3).add(1); // This edge creates the cycle

        // Using Kahn's (_1_BFS)
        List<Integer> result_cycle_kahn = sorter.topoSortKahn(V_cycle, adj_cycle);
        if (result_cycle_kahn.isEmpty()) {
            System.out.println("Kahn's (_1_BFS): As expected, the result is empty because a cycle was detected.");
        } else {
            System.out.println("Kahn's (_1_BFS): Unexpected Topological Sort Order: " + result_cycle_kahn);
        }

        // Using _2_DFS
        List<Integer> result_cycle_dfs = sorter.topoSortDFS(V_cycle, adj_cycle);
        if (result_cycle_dfs.isEmpty()) {
            System.out.println("_2_DFS:          As expected, the result is empty because a cycle was detected.");
        } else {
            System.out.println("_2_DFS:          Unexpected Topological Sort Order: " + result_cycle_dfs);
        }
    }
}
