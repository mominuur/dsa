package leetcode.graph;

/**
 * LeetCode 1020: Number of Enclaves
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/number-of-enclaves/">Problem Link</a>
 * <p>
 * You are given an m x n binary matrix grid where 1 represents land and 0 represents water.
 * An enclave is a group of 1s (land cells) that are completely surrounded by 0s (water cells)
 * and cannot reach the boundary of the grid.
 * <p>
 * Return the number of land cells in all the enclaves.
 */
public class _06_NumberOfEnclaves_M {

    /**
     * Calculates the number of land cells that are not connected to the grid's boundary.
     *
     * @param grid The m x n matrix of 1s (land) and 0s (water).
     * @return The total number of land cells in enclaves.
     */
    public int numEnclaves(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int m = grid.length;
        int n = grid[0].length;

        // 1. "Sink" all land cells connected to the border by turning them into water (0).
        // Check first and last columns
        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }
            if (grid[i][n - 1] == 1) {
                dfs(grid, i, n - 1);
            }
        }

        // Check first and last rows
        for (int j = 0; j < n; j++) {
            if (grid[0][j] == 1) {
                dfs(grid, 0, j);
            }
            if (grid[m - 1][j] == 1) {
                dfs(grid, m - 1, j);
            }
        }

        // 2. Count the remaining land cells (1s), which are the enclaves.
        int enclaveCount = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    enclaveCount++;
                }
            }
        }

        return enclaveCount;
    }

    /**
     * Performs DFS to find all land cells connected to a starting cell and turns them to water (0).
     */
    private void dfs(int[][] grid, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;

        if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == 0) {
            return;
        }

        grid[r][c] = 0; // "Sink" the land cell

        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);
    }

    public static void main(String[] args) {
        _06_NumberOfEnclaves_M solution = new _06_NumberOfEnclaves_M();
        // The 3 '1's in the middle form an enclave. The '1' on the left border is not.
        // 0 0 0 0
        // 1 0 1 0
        // 0 1 1 0
        // 0 0 0 0
        int[][] grid = {
                {0, 0, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}
        };
        System.out.println("Input grid: " + java.util.Arrays.deepToString(grid));
        System.out.println("Number of enclaves: " + solution.numEnclaves(grid)); // Expected: 3
    }
}