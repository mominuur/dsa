package leetcode.graph;

/**
 * LeetCode 547: Number of Provinces
 * <p>
 * <a href="https://leetcode.com/problems/number-of-provinces/description/">Problem Link</a>
 * <p>
 * There are n cities. Some of them are connected, while some are not.
 * If city 'a' is connected directly with city 'b', and city 'b' is connected directly with city 'c',
 * then city 'a' is connected indirectly with city 'c'.
 * <p>
 * A province is a group of directly or indirectly connected cities and no other cities outside the group.
 * <p>
 * You are given an n x n matrix isConnected where isConnected[i][j] = 1 if the ith city and the jth city are
 * directly connected, and isConnected[i][j] = 0 otherwise.
 * <p>
 * Return the total number of provinces.
 */
public class _01_NumberOfProvinces_M {

    /**
     * Finds the number of provinces using Depth-First Search (DFS).
     *
     * @param isConnected An adjacency matrix representing the connections between cities.
     * @return The total number of provinces.
     */
    public int findCircleNum(int[][] isConnected) {
        // The number of cities is the number of rows/columns in the matrix.
        int n = isConnected.length;
        if (n == 0) {
            return 0;
        }

        // A boolean array to keep track of visited cities.
        boolean[] visited = new boolean[n];
        int provinceCount = 0;

        // Iterate through each city to find all provinces.
        for (int i = 0; i < n; i++) {
            // If a city has not been visited, it's the start of a new province.
            if (!visited[i]) {
                provinceCount++;
                // Start DFS to find all cities connected to the current city.
                dfs(i, isConnected, visited);
            }
        }

        return provinceCount;
    }

    /**
     * A recursive helper method to perform Depth-First Search.
     * It explores all cities connected to the starting 'city'.
     *
     * @param city        The current city to visit.
     * @param isConnected The adjacency matrix.
     * @param visited     The array to track visited cities.
     */
    private void dfs(int city, int[][] isConnected, boolean[] visited) {
        // Mark the current city as visited.
        visited[city] = true;

        // Explore all neighbors of the current city.
        for (int neighbor = 0; neighbor < isConnected.length; neighbor++) {
            // Check for a connection and if the neighbor has not been visited.
            if (isConnected[city][neighbor] == 1 && !visited[neighbor]) {
                // Recursively call DFS on the unvisited neighbor.
                dfs(neighbor, isConnected, visited);
            }
        }
    }

    public static void main(String[] args) {
        _01_NumberOfProvinces_M solution = new _01_NumberOfProvinces_M();

        // Test Case 1
        System.out.println("Test Case 1:");
        int[][] isConnected1 = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        System.out.println("Input: isConnected = [[1,1,0],[1,1,0],[0,0,1]]");
        int expected1 = 2;
        int result1 = solution.findCircleNum(isConnected1);
        System.out.println("Expected: " + expected1);
        System.out.println("Result:   " + result1);
        System.out.println("Pass:     " + (result1 == expected1));
        System.out.println();

        // Test Case 2
        System.out.println("Test Case 2:");
        int[][] isConnected2 = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        System.out.println("Input: isConnected = [[1,0,0],[0,1,0],[0,0,1]]");
        int expected2 = 3;
        int result2 = solution.findCircleNum(isConnected2);
        System.out.println("Expected: " + expected2);
        System.out.println("Result:   " + result2);
        System.out.println("Pass:     " + (result2 == expected2));
    }
}
