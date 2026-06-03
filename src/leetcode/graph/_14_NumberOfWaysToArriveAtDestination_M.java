package leetcode.graph;

import java.util.*;

/**
 * LeetCode 1976: Number of Ways to Arrive at Destination
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/">Problem Link</a>
 * <p>
 * You are in a city that consists of `n` intersections numbered from `0` to `n - 1` with
 * bidirectional roads between some intersections. The travel time between two intersections
 * is given by the `roads` array.
 * <p>
 * You are at intersection `0` and want to travel to intersection `n - 1`.
 * Return the number of ways you can arrive at your destination in the shortest amount of time.
 * Since the answer may be large, return it modulo `10^9 + 7`.
 */
public class _14_NumberOfWaysToArriveAtDestination_M {

    /**
     * Calculates the number of shortest paths from node 0 to node n-1.
     * <p>
     * This problem requires finding the shortest path time and also counting how many
     * distinct paths achieve this time. We can solve this by augmenting Dijkstra's algorithm.
     * <p>
     * We use a `dist` array to store the shortest time to each node and a `ways` array
     * to store the number of shortest paths to each node.
     * <p>
     * When exploring neighbors, if we find a path to a neighbor that is shorter than any
     * path found so far, we update its distance and set its number of ways equal to the
     * number of ways of the current node.
     * <p>
     * If we find a path with the exact same shortest distance, it means we've found an
     * alternative shortest path. In this case, we add the number of ways of the current
     * node to the neighbor's ways count.
     *
     * @param n     The number of intersections.
     * @param roads A 2D array where each element is `[u, v, time]`.
     * @return The number of shortest paths from 0 to n-1, modulo 10^9 + 7.
     */
    public int countPaths(int n, int[][] roads) {
        // 1. Build the graph using an adjacency list.
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            // Roads are bi-directional
            adj.get(road[0]).add(new int[]{road[1], road[2]});
            adj.get(road[1]).add(new int[]{road[0], road[2]});
        }

        // 2. Initialize distances, ways, and priority queue.
        long[] dist = new long[n]; // Use long to prevent overflow with large times
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] ways = new int[n];
        int mod = 1_000_000_007;

        // Priority queue stores {time, node}. It's a min-heap on time.
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));

        // Start from node 0
        dist[0] = 0;
        ways[0] = 1;
        pq.offer(new long[]{0, 0}); // {time, node}

        // 3. Process nodes using modified Dijkstra's algorithm.
        while (!pq.isEmpty()) {
            long[] current = pq.poll();
            long time = current[0];
            int u = (int) current[1];

            // If we've found a better path already, skip.
            if (time > dist[u]) {
                continue;
            }

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int timeToV = edge[1];

                // Case 1: Found a new shorter path to v.
                if (dist[u] + timeToV < dist[v]) {
                    dist[v] = dist[u] + timeToV;
                    ways[v] = ways[u]; // Inherit ways from the parent node u
                    pq.offer(new long[]{dist[v], v});
                }
                // Case 2: Found another path with the same shortest time.
                else if (dist[u] + timeToV == dist[v]) {
                    ways[v] = (ways[v] + ways[u]) % mod;
                }
            }
        }

        // The result is the number of ways to reach the destination node n-1.
        return ways[n - 1];
    }
}