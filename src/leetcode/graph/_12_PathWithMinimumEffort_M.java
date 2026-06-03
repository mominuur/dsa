package leetcode.graph;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * LeetCode 1631: Path With Minimum Effort
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/path-with-minimum-effort/">Problem Link</a>
 * <p>
 * You are a hiker preparing for an upcoming hike. You are given a 2D array `heights`
 * of size `rows x columns`, where `heights[row][col]` represents the height of the cell `(row, col)`.
 * You are situated in the top-left cell, `(0, 0)`, and you hope to travel to the bottom-right cell,
 * `(rows-1, columns-1)`. You can move up, down, left, or right.
 * <p>
 * The effort of a route is the maximum absolute difference in heights between two consecutive cells of the route.
 * Return the minimum effort required to travel from the top-left cell to the bottom-right cell.
 */
public class _12_PathWithMinimumEffort_M {

    /**
     * Solves the problem using Dijkstra's algorithm.
     * <p>
     * The grid is treated as a graph where each cell is a node. The "distance" or "cost"
     * to travel between two adjacent cells is the absolute difference in their heights.
     * The goal is to find a path from (0,0) to (rows-1, cols-1) such that the maximum
     * edge weight (effort) along the path is minimized.
     * <p>
     * We use a priority queue to always explore the path with the minimum effort seen so far.
     *
     * @param heights A 2D array representing the heights of the terrain.
     * @return The minimum effort required to travel from the top-left to the bottom-right.
     */
    public int minimumEffortPath(int[][] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }

        int rows = heights.length;
        int cols = heights[0].length;

        // efforts[r][c] stores the minimum effort to reach cell (r, c) from (0, 0)
        int[][] efforts = new int[rows][cols];
        for (int[] row : efforts) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        efforts[0][0] = 0;

        // PriorityQueue stores {effort, row, col} and sorts by effort
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0, 0}); // {effort, row, col}

        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int effort = current[0];
            int r = current[1];
            int c = current[2];

            // If we have found a better path to this cell already, skip
            if (effort > efforts[r][c]) {
                continue;
            }

            // If we reached the destination, return the effort
            if (r == rows - 1 && c == cols - 1) {
                return effort;
            }

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    // The effort to move to the neighbor
                    int edgeEffort = Math.abs(heights[nr][nc] - heights[r][c]);
                    // The new path's effort is the max of the current path's effort and the new edge's effort
                    int newEffortForPath = Math.max(effort, edgeEffort);

                    // If we found a path with less effort to the neighbor, update and explore
                    if (newEffortForPath < efforts[nr][nc]) {
                        efforts[nr][nc] = newEffortForPath;
                        pq.offer(new int[]{newEffortForPath, nr, nc});
                    }
                }
            }
        }

        return 0; // Should not be reached if a path exists
    }

    public static void main(String[] args) {
        _12_PathWithMinimumEffort_M solution = new _12_PathWithMinimumEffort_M();
        int[][] heights1 = {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        System.out.println("Minimum effort for heights1: " + solution.minimumEffortPath(heights1)); // Expected: 2

        int[][] heights2 = {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}};
        System.out.println("Minimum effort for heights2: " + solution.minimumEffortPath(heights2)); // Expected: 1
    }
}