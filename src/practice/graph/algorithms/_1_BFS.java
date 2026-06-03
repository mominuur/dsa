package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class _1_BFS {
    /**
     * Performs a Breadth-First Search traversal on a single component of a graph
     * starting from a given node.
     *
     * @param adjacencyList The graph represented as an adjacency list.
     * @param startNode     The node to start the traversal from.
     * @param visited       A boolean array to track visited nodes across components.
     * @param bfsResult     The list to which the traversal order will be added.
     */
    public void bfsTraversal(List<List<Integer>> adjacencyList, int startNode, boolean[] visited, List<Integer> bfsResult) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(startNode);
        visited[startNode] = true;

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();
            bfsResult.add(currentNode);
            for (int neighbor : adjacencyList.get(currentNode)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        _1_BFS bfs = new _1_BFS();
        int numVertices = 7;
        List<List<Integer>> adjacencyList = new ArrayList<>(numVertices);

        for (int i = 0; i < numVertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Component 1: 0-1-2
        adjacencyList.get(0).add(1);
        adjacencyList.get(1).add(0);
        adjacencyList.get(1).add(2);
        adjacencyList.get(2).add(1);

        // Component 2: 3-4
        adjacencyList.get(3).add(4);
        adjacencyList.get(4).add(3);

        // Component 3: 5-6 (Node 5 is connected to 6, but 6 has no outgoing edges listed)
        adjacencyList.get(5).add(6);

        System.out.println("Graph Adjacency List (representing a disconnected graph):");
        for (int i = 0; i < adjacencyList.size(); i++) {
            System.out.println("Node " + i + ": " + adjacencyList.get(i));
        }

        System.out.println("\n_1_BFS Traversal Result:");

        // The main method now contains the loop to handle disconnected components.
        List<Integer> traversalResult = new ArrayList<>();
        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++) {
            if (!visited[i]) {
                // For each unvisited node, start a new _1_BFS traversal.
                bfs.bfsTraversal(adjacencyList, i, visited, traversalResult);
            }
        }

        // Expected output will traverse component 1, then 2, then 3.
        // e.g., [0, 1, 2, 3, 4, 5, 6]
        System.out.println(traversalResult);
    }
}
