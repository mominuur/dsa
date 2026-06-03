package leetcode.graph;

import java.util.Arrays;

/**
 * LeetCode 733: Flood Fill
 * <p>
 * Difficulty: Easy
 * <p>
 * <a href="https://leetcode.com/problems/flood-fill/">Problem Link</a>
 * <p>
 * An image is represented by an m x n integer grid image where image[i][j] represents the pixel value of the image.
 * You are also given three integers sr, sc, and color. You should perform a flood fill on the image starting from
 * the pixel image[sr][sc].
 * <p>
 * To perform a flood fill, consider the starting pixel, plus any pixels connected 4-directionally to the starting
 * pixel of the same color as the starting pixel, plus any pixels connected 4-directionally to those pixels
 * (also with the same color), and so on. Replace the color of all the aforementioned pixels with color.
 * <p>
 * Return the modified image after performing the flood fill.
 */
public class _03_FloodFill_E {

    /**
     * Fills the connected component of a starting pixel with a new color using Depth-First Search (DFS).
     *
     * @param image The image grid.
     * @param sr    The starting row.
     * @param sc    The starting column.
     * @param color The new color to fill with.
     * @return The modified image.
     */
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        // If the starting pixel already has the target color, no changes are needed.
        // This also prevents infinite recursion if the original and new colors are the same.
        if (originalColor != color) {
            dfs(image, sr, sc, originalColor, color);
        }
        return image;
    }

    /**
     * Helper method to perform the recursive DFS traversal.
     *
     * @param image         The image grid.
     * @param r             The current row.
     * @param c             The current column.
     * @param originalColor The color of the component to be replaced.
     * @param newColor      The new color.
     */
    private void dfs(int[][] image, int r, int c, int originalColor, int newColor) {
        // Base case: Check for out-of-bounds or if the pixel is not of the original color.
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != originalColor) {
            return;
        }

        // Change the color of the current pixel.
        image[r][c] = newColor;

        // Recursively call for 4-directional neighbors.
        dfs(image, r + 1, c, originalColor, newColor); // Down
        dfs(image, r - 1, c, originalColor, newColor); // Up
        dfs(image, r, c + 1, originalColor, newColor); // Right
        dfs(image, r, c - 1, originalColor, newColor); // Left
    }

    public static void main(String[] args) {
        _03_FloodFill_E solution = new _03_FloodFill_E();

        // Test Case 1
        System.out.println("Test Case 1:");
        int[][] image1 = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int sr = 1, sc = 1, color = 2;
        System.out.println("Input Image: " + Arrays.deepToString(image1));
        System.out.println("Input sr: " + sr + ", sc: " + sc + ", color: " + color);

        int[][] expected1 = {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}};
        int[][] result1 = solution.floodFill(image1, sr, sc, color);

        System.out.println("Expected: " + Arrays.deepToString(expected1));
        System.out.println("Result:   " + Arrays.deepToString(result1));
        System.out.println("Pass:     " + Arrays.deepEquals(result1, expected1));
        System.out.println();
    }
}