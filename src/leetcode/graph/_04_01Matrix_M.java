package leetcode.graph;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 542: 01 Matrix
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/01-matrix/">Problem Link</a>
 * <p>
 * Given an m x n binary matrix mat, return the distance of the nearest 0 for each cell.
 * The distance between two adjacent cells is 1.
 */
public class _04_01Matrix_M {

    /**
     * Finds the distance of the nearest 0 for each cell using Breadth-First Search (BFS).
     *
     * @param mat The input binary matrix.
     * @return The matrix with distances to the nearest 0.
     */
    public int[][] updateMatrix(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return mat;
        }

        int m = mat.length;
        int n = mat[0].length;
        Queue<int[]> queue = new LinkedList<>();

        // Add all 0s to the queue and mark 1s as unvisited (-1)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                } else {
                    mat[i][j] = -1; // Mark as unvisited
                }
            }
        }

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int distance = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                int r = cell[0];
                int c = cell[1];

                for (int[] dir : dirs) {
                    int newR = r + dir[0];
                    int newC = c + dir[1];
                    if (newR >= 0 && newR < m && newC >= 0 && newC < n && mat[newR][newC] == -1) {
                        mat[newR][newC] = distance;
                        queue.offer(new int[]{newR, newC});
                    }
                }
            }
            distance++;
        }

        return mat;
    }

    public static void main(String[] args) {
        _04_01Matrix_M solution = new _04_01Matrix_M();

        // Test Case 1
        System.out.println("Test Case 1:");
        int[][] mat1 = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        System.out.println("Input Matrix: " + Arrays.deepToString(mat1));

        int[][] expected1 = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] result1 = solution.updateMatrix(mat1);

        System.out.println("Expected: " + Arrays.deepToString(expected1));
        System.out.println("Result:   " + Arrays.deepToString(result1));
        System.out.println("Pass:     " + Arrays.deepEquals(result1, expected1));
        System.out.println();

        // Test Case 2
        System.out.println("Test Case 2:");
        int[][] mat2 = {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}};
        System.out.println("Input Matrix: " + Arrays.deepToString(mat2));

        int[][] expected2 = {{0, 0, 0}, {0, 1, 0}, {1, 2, 1}};
        int[][] result2 = solution.updateMatrix(mat2);

        System.out.println("Expected: " + Arrays.deepToString(expected2));
        System.out.println("Result:   " + Arrays.deepToString(result2));
        System.out.println("Pass:     " + Arrays.deepEquals(result2, expected2));
        System.out.println();
    }
}