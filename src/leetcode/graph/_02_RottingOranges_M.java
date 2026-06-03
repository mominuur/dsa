package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 994: Rotting Oranges
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/rotting-oranges/">Problem Link</a>
 * <p>
 * You are given an m x n grid where each cell can have one of three values:
 * <ul>
 *     <li>0 representing an empty cell,</li>
 *     <li>1 representing a fresh orange, or</li>
 *     <li>2 representing a rotten orange.</li>
 * </ul>
 * Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
 * <p>
 * Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is impossible, return -1.
 */
public class _02_RottingOranges_M {

    /**
     * Calculates the minimum time for all oranges to rot using Breadth-First Search (BFS).
     * This is a classic multi-source BFS problem.
     *
     * @param grid The m x n grid of oranges.
     * @return The minimum minutes required, or -1 if impossible.
     */
    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshOranges = 0;

        // Step 1: Find all initial rotten oranges and count fresh oranges.
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshOranges++;
                }
            }
        }

        // If there are no fresh oranges to begin with, no time is needed.
        if (freshOranges == 0) {
            return 0;
        }

        int minutes = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        // Step 2: Perform BFS level by level. Each level represents one minute.
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            boolean rottedThisMinute = false;

            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.poll();
                int r = current[0];
                int c = current[1];

                for (int[] dir : directions) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    // Check if the neighbor is in bounds and is a fresh orange.
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2; // It becomes rotten.
                        freshOranges--;
                        queue.offer(new int[]{nr, nc});
                        rottedThisMinute = true;
                    }
                }
            }

            if (rottedThisMinute) {
                minutes++;
            }
        }

        // Step 3: After BFS, if fresh oranges remain, it's impossible.
        return freshOranges == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        _02_RottingOranges_M solution = new _02_RottingOranges_M();

        // Test Case 1
        System.out.println("Test Case 1:");
        int[][] grid1 = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        System.out.println("Input: grid = [[2,1,1],[1,1,0],[0,1,1]]");
        int expected1 = 4;
        int result1 = solution.orangesRotting(grid1);
        System.out.println("Expected: " + expected1);
        System.out.println("Result:   " + result1);
        System.out.println("Pass:     " + (result1 == expected1));
        System.out.println();

        // Test Case 2
        System.out.println("Test Case 2:");
        int[][] grid2 = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        System.out.println("Input: grid = [[2,1,1],[0,1,1],[1,0,1]]");
        int expected2 = -1;
        int result2 = solution.orangesRotting(grid2);
        System.out.println("Expected: " + expected2);
        System.out.println("Result:   " + result2);
        System.out.println("Pass:     " + (result2 == expected2));
    }
}