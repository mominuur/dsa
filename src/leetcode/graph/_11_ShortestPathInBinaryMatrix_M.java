package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 1091: Shortest Path in Binary Matrix
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/shortest-path-in-binary-matrix/">Problem Link</a>
 * <p>
 * This class provides a solution using Breadth-First Search (BFS) to find the
 * shortest path in an n x n binary matrix.
 */
public class _11_ShortestPathInBinaryMatrix_M {

    /**
     * Finds the length of the shortest clear path from the top-left to the bottom-right
     * of a binary matrix using Breadth-First Search (BFS).
     * <p>
     * A clear path consists of cells with a value of 0, connected 8-directionally.
     * The length of the path is the number of cells in it.
     *
     * @param grid The n x n binary matrix where 0 is a clear path and 1 is an obstacle.
     * @return The length of the shortest path, or -1 if no path exists.
     */
    public int shortestPathBinaryMatrix(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return -1;
        }

        int n = grid.length;

        // Initial checks: If start or end is blocked, no path is possible.
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
            return -1;
        }

        // Directions for 8-directional connectivity (including diagonals).
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            { 0, -1},          { 0, 1},
            { 1, -1}, { 1, 0}, { 1, 1}
        };

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0}); // Start BFS from the top-left cell.
        grid[0][0] = 1; // Mark the starting cell as visited by setting it to 1.

        int pathLength = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.poll();
                int r = current[0];
                int c = current[1];

                // If we've reached the destination, return the current path length.
                if (r == n - 1 && c == n - 1) {
                    return pathLength;
                }

                // Explore all 8 neighbors.
                for (int[] dir : directions) {
                    int newR = r + dir[0];
                    int newC = c + dir[1];

                    // Check if the neighbor is valid:
                    // 1. Within grid bounds.
                    // 2. Is a clear path (grid[newR][newC] == 0).
                    if (newR >= 0 && newR < n && newC >= 0 && newC < n && grid[newR][newC] == 0) {
                        grid[newR][newC] = 1; // Mark as visited to avoid cycles.
                        queue.offer(new int[]{newR, newC});
                    }
                }
            }
            pathLength++; // Increment path length after exploring a complete level.
        }

        // If the queue becomes empty and we haven't reached the destination, no path exists.
        return -1;
    }

    public static void main(String[] args) {
        _11_ShortestPathInBinaryMatrix_M solution = new _11_ShortestPathInBinaryMatrix_M();

        int[][] grid1 = {{0, 1}, {1, 0}};
        System.out.println("Shortest path for grid 1: " + solution.shortestPathBinaryMatrix(grid1));
        // Expected: 2

        int[][] grid2 = {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        System.out.println("Shortest path for grid 2: " + solution.shortestPathBinaryMatrix(grid2));
        // Expected: 4

        int[][] grid3 = {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        System.out.println("Shortest path for grid 3: " + solution.shortestPathBinaryMatrix(grid3));
        // Expected: -1
    }
}