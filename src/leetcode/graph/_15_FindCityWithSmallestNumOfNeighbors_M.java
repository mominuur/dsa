package leetcode.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 1334: Find the City With the Smallest Number of Neighbors at a Threshold Distance
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/">Problem Link</a>
 * <p>
 * This class provides a solution to find the city with the smallest number of reachable
 * cities within a given distance threshold.
 */
public class _15_FindCityWithSmallestNumOfNeighbors_M {

    /**
     * Finds the city with the minimum number of neighbors within a given distance threshold.
     * <p>
     * This problem can be modeled as finding the shortest paths between all pairs of cities
     * and then, for each city, counting how many other cities are reachable within the
     * `distanceThreshold`. The Floyd-Warshall algorithm is well-suited for this All-Pairs
     * Shortest Path (APSP) problem, especially with the given constraint of n <= 100.
     * <p>
     * The algorithm works as follows:
     * 1.  Initialize a 2D distance matrix `dist[n][n]` where `dist[i][j]` stores the
     *     shortest distance between city `i` and city `j`. Initialize diagonal elements
     *     to 0 and all other elements to a large value (infinity).
     * 2.  Populate the matrix with the initial edge weights from the `flights` array. Since
     *     the graph is undirected, we set `dist[u][v] = weight` and `dist[v][u] = weight`.
     * 3.  Run the Floyd-Warshall algorithm. It iteratively considers each city `k` as an
     *     intermediate city in the path from `i` to `j` and updates the shortest path if
     *     `dist[i][k] + dist[k][j]` is smaller than the current `dist[i][j]`.
     * 4.  After computing all-pairs shortest paths, iterate through each city `i` and count
     *     the number of cities `j` (where `i != j`) such that `dist[i][j] <= distanceThreshold`.
     * 5.  Keep track of the city with the minimum count. If there's a tie, the problem
     *     statement requires us to choose the city with the greater index.
     *
     * <p>
     * Time Complexity: O(n^3), where n is the number of cities. The three nested loops
     * of the Floyd-Warshall algorithm dominate the runtime.
     * Space Complexity: O(n^2) for the distance matrix.
     *
     * @param n The number of cities.
     * @param edges A 2D array where each element is `[from, to, weight]`.
     * @param distanceThreshold The maximum distance to a neighbor.
     * @return The city with the smallest number of neighbors within the threshold. If there's a tie,
     *         return the city with the largest index.
     */
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Use a large number to represent infinity, avoiding overflow from addition.
        int INF = (int) 1e9;
        int[][] dist = new int[n][n];

        // Step 1: Initialize distance matrix
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        // Step 2: Populate with initial edge weights (undirected graph)
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            dist[u][v] = weight;
            dist[v][u] = weight;
        }

        // Step 3: Floyd-Warshall algorithm
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        // Step 4 & 5: Find the city with the smallest number of reachable neighbors
        int minReachableCities = n;
        int resultCity = -1;

        for (int i = 0; i < n; i++) {
            int reachableCities = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= distanceThreshold) {
                    reachableCities++;
                }
            }

            // If the current city `i` has fewer neighbors, it becomes the new result.
            // If it has an equal number of neighbors (`<=`), we also update the result to `i`.
            // This handles the tie-breaking rule, as we need to return the city with the
            // largest index in case of a tie, and our loop processes cities in increasing order of index.
            if (reachableCities <= minReachableCities) {
                minReachableCities = reachableCities;
                resultCity = i;
            }
        }

        return resultCity;
    }

    /**
     * Finds the city using Dijkstra's algorithm run from each city.
     * <p>
     * This is an alternative to the Floyd-Warshall approach. Instead of computing all-pairs
     * shortest paths at once, we can run a single-source shortest path (SSSP) algorithm from
     * each city to find the distances to all other cities. Dijkstra's algorithm is perfect for this
     * since all edge weights are non-negative.
     * <p>
     * The algorithm works as follows:
     * 1.  Build an adjacency list representation of the graph from the `edges` array.
     * 2.  Iterate through each city `i` from `0` to `n-1`, treating it as the source.
     * 3.  For each source city `i`, run Dijkstra's algorithm to find the shortest distance
     *     from `i` to all other cities.
     * 4.  After the algorithm finds all shortest paths from `i`, count how many other cities `j`
     *     are reachable with a distance less than or equal to `distanceThreshold`.
     * 5.  Keep track of the city with the minimum count. If there's a tie, choose the city
     *     with the greater index.
     *
     * <p>
     * Time Complexity: O(n * (E + n log n)), where n is the number of cities and E is the
     * number of edges. We run Dijkstra's algorithm from each of the n cities. A single
     * Dijkstra run with a priority queue is O(E + n log n).
     * Space Complexity: O(n + E) for the adjacency list and O(n) for the distance array
     * in each Dijkstra run.
     *
     * @param n The number of cities.
     * @param edges A 2D array where each element is `[from, to, weight]`.
     * @param distanceThreshold The maximum distance to a neighbor.
     * @return The city with the smallest number of neighbors within the threshold.
     */
    public int findTheCityDijkstra(int n, int[][] edges, int distanceThreshold) {
        // Step 1: Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            adj.get(u).add(new int[]{v, weight});
            adj.get(v).add(new int[]{u, weight});
        }

        int minReachableCities = n;
        int resultCity = -1;

        // Step 2: Iterate through each city as a source
        for (int i = 0; i < n; i++) {
            int reachableCities = dijkstra(i, n, adj, distanceThreshold);

            // If the current city `i` has fewer neighbors, it becomes the new result.
            // If it has an equal number of neighbors (`<=`), we also update the result to `i`.
            // This handles the tie-breaking rule, as we need to return the city with the
            // largest index in case of a tie, and our loop processes cities in increasing order of index.
            if (reachableCities <= minReachableCities) {
                minReachableCities = reachableCities;
                resultCity = i;
            }
        }

        return resultCity;
    }

    /**
     * Helper function to run Dijkstra's from a source city and count reachable neighbors.
     */
    private int dijkstra(int src, int n, List<List<int[]>> adj, int threshold) {
        // PriorityQueue stores {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;
        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int d = current[0];
            int u = current[1];

            if (d > dist[u]) {
                continue;
            }

            for (int[] neighbor : adj.get(u)) {
                int v = neighbor[0];
                int weight = neighbor[1];
                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }

        int reachableCount = 0;
        for (int i = 0; i < n; i++) {
            if (i != src && dist[i] <= threshold) {
                reachableCount++;
            }
        }
        return reachableCount;
    }
}