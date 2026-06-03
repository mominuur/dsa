package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.List;

public class _2_DFS {
    /**
     * Performs a Depth-First Search traversal on a single component of a graph
     * starting from a given node using recursion.
     *
     * @param adjacencyList The graph represented as an adjacency list.
     * @param currentNode   The node to start the traversal from.
     * @param visited       A boolean array to track visited nodes across components.
     * @param dfsResult     The list to which the traversal order will be added.
     */
    public void dfsTraversal(List<List<Integer>> adjacencyList, int currentNode, boolean[] visited, List<Integer> dfsResult) {
        // Mark the current node as visited and add it to the result list.
        visited[currentNode] = true;
        dfsResult.add(currentNode);

        // Recur for all the vertices adjacent to this vertex.
        for (int neighbor : adjacencyList.get(currentNode)) {
            if (!visited[neighbor]) {
                dfsTraversal(adjacencyList, neighbor, visited, dfsResult);
            }
        }
    }

    public static void main(String[] args) {
        _2_DFS IIDfs = new _2_DFS();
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

        // Component 3: 5-6
        adjacencyList.get(5).add(6);

        System.out.println("Graph Adjacency List (representing a disconnected graph):");
        for (int i = 0; i < adjacencyList.size(); i++) {
            System.out.println("Node " + i + ": " + adjacencyList.get(i));
        }

        System.out.println("\n_2_DFS Traversal Result:");

        List<Integer> traversalResult = new ArrayList<>();
        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++) {
            if (!visited[i]) {
                IIDfs.dfsTraversal(adjacencyList, i, visited, traversalResult);
            }
        }

        // A possible _2_DFS output for this graph: [0, 1, 2, 3, 4, 5, 6]
        System.out.println(traversalResult);
    }
}
