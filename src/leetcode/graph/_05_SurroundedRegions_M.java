package leetcode.graph;

import java.util.Arrays;

/**
 * LeetCode 130: Surrounded Regions
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/surrounded-regions/">Problem Link</a>
 * <p>
 * Given an m x n matrix board containing 'X' and 'O', capture all regions that are 4-directionally surrounded by 'X'.
 * A region is captured by flipping all 'O's into 'X's in that surrounded region.
 */
public class _05_SurroundedRegions_M {

    /**
     * Captures surrounded regions of 'O's by first identifying and marking
     * 'O's connected to the border, and then flipping the rest.
     *
     * @param board The m x n matrix of 'X's and 'O's.
     */
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int m = board.length;
        int n = board[0].length;

        // 1. Mark 'O's on the border and their connected 'O's as 'E' (Escaped).
        // Check first and last columns
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }
            if (board[i][n - 1] == 'O') {
                dfs(board, i, n - 1);
            }
        }

        // Check first and last rows
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j);
            }
            if (board[m - 1][j] == 'O') {
                dfs(board, m - 1, j);
            }
        }

        // 2. Flip the remaining 'O's to 'X's and the 'E's back to 'O's.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X'; // Captured
                } else if (board[i][j] == 'E') {
                    board[i][j] = 'O'; // Escaped, revert back
                }
            }
        }
    }

    /**
     * Performs DFS to find all 'O's connected to a starting 'O' and marks them as 'E'.
     */
    private void dfs(char[][] board, int r, int c) {
        int m = board.length;
        int n = board[0].length;

        // Base cases for recursion: out of bounds or not an 'O'
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] != 'O') {
            return;
        }

        // Mark the current cell as escaped
        board[r][c] = 'E';

        // Visit neighbors
        dfs(board, r + 1, c);
        dfs(board, r - 1, c);
        dfs(board, r, c + 1);
        dfs(board, r, c - 1);
    }

    public static void main(String[] args) {
        _05_SurroundedRegions_M solution = new _05_SurroundedRegions_M();

        System.out.println("--- Test Case 1 ---");
        char[][] board1 = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'O', 'X', 'X'}
        };
        System.out.println("Original board: " + Arrays.deepToString(board1));
        solution.solve(board1);
        System.out.println("Solved board:   " + Arrays.deepToString(board1));
        // Expected:
        // X X X X
        // X X X X
        // X X X X
        // X O X X

        System.out.println("\n--- Test Case 2 ---");
        char[][] board2 = {
                {'X', 'O', 'X'},
                {'X', 'O', 'X'},
                {'X', 'O', 'X'}
        };
        System.out.println("Original board: " + Arrays.deepToString(board2));
        //solution.solve(board2);
        System.out.println("Solved board:   " + Arrays.deepToString(board2));
        // Expected: (No change)
        // X O X
        // X O X
        // X O X
    }
}