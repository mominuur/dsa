package practice.graph.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


/**
 * Finds the shortest path from a source vertex to all other vertices in an unweighted graph.
 * This problem is typically solved using Breadth-First Search (_1_BFS).
 */
public class _4_ShortestPathUnweighted {

    /**
     * Calculates the shortest path from a source vertex to all other vertices
     * in an unweighted graph using Breadth-First Search (_1_BFS).
     *
     * @param V      The number of vertices in the graph.
     * @param adj    The adjacency list representation of the graph.
     * @param source The source vertex (from 0 to V-1).
     * @return An array where the value at index i is the shortest distance from the source to vertex i.
     *         Unreachable vertices will have a value of Integer.MAX_VALUE, which can be checked against.
     *         Alternatively, -1 can be used to signify unreachable.
     */
    public int[] findShortestPath(int V, List<List<Integer>> adj, int source) {
        int[] dist = new int[V];
        // Using Integer.MAX_VALUE is a common convention for unvisited/unreachable nodes.
        Arrays.fill(dist, Integer.MAX_VALUE);
        Queue<Integer> q = new LinkedList<>();

        q.offer(source);
        dist[source] = 0;

        while (!q.isEmpty()){
            int current = q.poll();
             // Using singular for the loop variable is more conventional.
             for(int neighbor : adj.get(current)){
                 // If the neighbor hasn't been visited yet.
                 if(dist[neighbor] == Integer.MAX_VALUE){
                     dist[neighbor] = dist[current] + 1;
                     q.offer(neighbor);
                 }
             }
        }

        // Optional: Convert MAX_VALUE back to -1 for unreachable nodes if that's the desired output format.
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                dist[i] = -1;
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        _4_ShortestPathUnweighted pathfinder = new _4_ShortestPathUnweighted();
        int V = 9;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Example graph from GeeksForGeeks
        adj.get(0).addAll(Arrays.asList(1, 3));
        adj.get(1).addAll(Arrays.asList(0, 2, 3));
        adj.get(2).addAll(Arrays.asList(1, 6));
        adj.get(3).addAll(Arrays.asList(0, 4));
        adj.get(4).addAll(Arrays.asList(3, 5));
        adj.get(5).addAll(Arrays.asList(4, 6));
        adj.get(6).addAll(Arrays.asList(2, 7, 8));
        adj.get(7).addAll(Arrays.asList(6, 8));
        adj.get(8).addAll(Arrays.asList(6, 7));

        int source = 0;
        int[] distances = pathfinder.findShortestPath(V, adj, source);

        System.out.println("Shortest distances from source vertex " + source + ":");
        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + ": " + distances[i]);
        }
    }
}