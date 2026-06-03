package leetcode.graph;

import java.util.*;

/**
 * LeetCode 787: Cheapest Flights Within K Stops
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/cheapest-flights-within-k-stops/">Problem Link</a>
 * <p>
 * This class provides a solution to find the cheapest flight from a source to a destination
 * with at most k stops.
 */
public class _12_CheapestFlightsWithinKStops_M {

    /**
     * Finds the cheapest price from src to dst with at most k stops using a modified
     * Dijkstra's algorithm.
     *
     * This implementation uses a simple Queue (BFS-style), which is essentially a
     * Bellman-Ford approach. It explores paths level by level based on the number of stops.
     * While correct, it can be less efficient than a Dijkstra-based approach because it
     * may explore paths that are not cost-optimal.
     * 
     * @param n The number of cities.
     * @param flights A 2D array where each element is `[from, to, price]`.
     * @param src The source city.
     * @param dst The destination city.
     * @param K The maximum number of stops allowed.
     * @return The cheapest price, or -1 if no such path exists.
     */
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int K) {

        // Create the adjacency list to represent airports and flights as a graph
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges for the flights to the adjacency list
        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }

        // Create a queue to store the node, its distance from the source, and the number of stops
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, src, 0});  // Push the source node with 0 stops and 0 cost

        // Create a distance array to store the minimum cost to reach each node
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // BFS traversal with a queue to process the nodes
        while (!q.isEmpty()) {
            int[] current = q.poll();
            int stops = current[0];  // Number of stops so far
            int node = current[1];  // Current node
            int cost = current[2];  // Cost to reach the current node

            // If the number of stops exceeds K, continue to the next iteration
            if (stops > K)
                continue;

            // Iterate over all the adjacent nodes (next destinations)
            for (int[] adjNode : adj.get(node)) {
                int nextNode = adjNode[0];  // Next destination node
                int edW = adjNode[1];  // Cost of the flight to the next destination

                // If a shorter path to the adjacent node is found, update the distance
                if (cost + edW < dist[nextNode] && stops <= K) {
                    dist[nextNode] = cost + edW;  // Update the distance
                    q.offer(new int[]{stops + 1, nextNode, cost + edW});  // Push the new node with updated stops and cost
                }
            }
        }

        // If destination node is unreachable, return -1
        if (dist[dst] == Integer.MAX_VALUE)
            return -1;

        return dist[dst];  // Return the minimum cost to reach the destination
    }

    /**
     * Finds the cheapest price using the Bellman-Ford algorithm.
     * <p>
     * This approach is a bottom-up dynamic programming solution. It iteratively
     * relaxes all edges for k+1 steps. In each step <code>i</code>, it calculates
     * the minimum cost to reach any node using at most <code>i</code> flights.
     *
     * @param n The number of cities.
     * @param flights A 2D array where each element is `[from, to, price]`.
     * @param src The source city.
     * @param dst The destination city.
     * @param k The maximum number of stops allowed.
     * @return The cheapest price, or -1 if no such path exists.
     */
    public int findCheapestPriceBellmanFord(int n, int[][] flights, int src, int dst, int k) {
        // prices[j] will store the cheapest price from src to j
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        // We iterate k+1 times, for 0 to k stops (i.e., 1 to k+1 flights)
        for (int i = 0; i <= k; i++) {
            // Use a temporary array to store prices for the current iteration.
            // This is crucial to ensure we only use paths of length `i-1`
            // to calculate paths of length `i`.
            int[] tmpPrices = prices.clone();

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                // If the source of the flight is unreachable, we can't use this flight
                if (prices[from] == Integer.MAX_VALUE) {
                    continue;
                }

                // Relaxation step: check if this flight creates a cheaper path to `to`
                if (prices[from] + price < tmpPrices[to]) {
                    tmpPrices[to] = prices[from] + price;
                }
            }
            // Update the prices for the next iteration
            prices = tmpPrices;
        }

        // After k+1 iterations, if prices[dst] is still infinity, it's unreachable.
        return prices[dst] == Integer.MAX_VALUE ? -1 : prices[dst];
    }

    public static void main(String[] args) {
        _12_CheapestFlightsWithinKStops_M solution = new _12_CheapestFlightsWithinKStops_M();

        // Example 1
        int n1 = 4, src1 = 0, dst1 = 3, k1 = 1;
        int[][] flights1 = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        System.out.println("Cheapest price for example 1 (Bellman-Ford): " + solution.findCheapestPriceBellmanFord(n1, flights1, src1, dst1, k1)); // Expected: 700

        // Example 2
        int n2 = 3, src2 = 0, dst2 = 2, k2 = 1;
        int[][] flights2 = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        System.out.println("Cheapest price for example 2 (Bellman-Ford): " + solution.findCheapestPriceBellmanFord(n2, flights2, src2, dst2, k2)); // Expected: 200
    }
}