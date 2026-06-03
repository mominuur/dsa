package leetcode.graph;

import java.util.*;

/**
 * LeetCode 743: Network Delay Time
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/network-delay-time/">Problem Link</a>
 * <p>
 * You are given a network of `n` nodes, labeled from `1` to `n`. You are also given `times`,
 * a list of travel times as directed edges `times[i] = [ui, vi, wi]`, where `ui` is the
 * source node, `vi` is the target node, and `wi` is the time it takes for a signal to
 * travel from source to target.
 * <p>
 * We will send a signal from a given node `k`. Return the minimum time it takes for all
 * `n` nodes to receive the signal. If it is impossible for all `n` nodes to receive the
 * signal, return `-1`.
 */
public class _13_NetworkDelayTime_M {

    /**
     * Calculates the minimum time for a signal to reach all nodes from a starting node `k`.
     * This problem is equivalent to finding the shortest path from a single source to all
     * other nodes in a weighted directed graph. The final answer is the maximum of these
     * shortest paths.
     * <p>
     * This implementation uses Dijkstra's algorithm with a Priority Queue.
     *
     * @param times A 2D array where each element is `[source, target, time]`.
     * @param n The total number of nodes in the network.
     * @param k The starting node for the signal.
     * @return The minimum time for the signal to reach all nodes, or -1 if not all nodes are reachable.
     */
    public int networkDelayTime(int[][] times, int n, int k) {
        // 1. Build the graph using an adjacency list.
        // The list at index `i` stores pairs of [neighbor, time].
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) { // Nodes are 1 to n, so use size n+1
            adj.add(new ArrayList<>());
        }
        for (int[] time : times) {
            int source = time[0];
            int dest = time[1];
            int travelTime = time[2];
            adj.get(source).add(new int[]{dest, travelTime});
        }

        // 2. Initialize distances and priority queue for Dijkstra's.
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Priority queue stores {time, node}. It's a min-heap on time.
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // Start from node k. Distance to itself is 0.
        dist[k] = 0;
        pq.offer(new int[]{0, k}); // {time, node}

        // 3. Process nodes using Dijkstra's algorithm.
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int time = current[0];
            int node = current[1];

            // If we've found a shorter path already, skip.
            if (time > dist[node]) {
                continue;
            }

            // Explore neighbors.
            for (int[] edge : adj.get(node)) {
                int neighbor = edge[0];
                int timeToNeighbor = edge[1];

                // If we found a shorter path to the neighbor, update it.
                if (dist[node] + timeToNeighbor < dist[neighbor]) {
                    dist[neighbor] = dist[node] + timeToNeighbor;
                    pq.offer(new int[]{dist[neighbor], neighbor});
                }
            }
        }

        // 4. Find the maximum shortest path. This is the time for the signal to reach the last node.
        int maxDelay = 0;
        for (int i = 1; i <= n; i++) {
            // If any node is unreachable, its distance will be MAX_VALUE.
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            maxDelay = Math.max(maxDelay, dist[i]);
        }


        return maxDelay;
    }
}