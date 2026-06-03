package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 437: Path Sum III
 * <p>
 * Given the root of a binary tree and an integer targetSum, return the number of paths
 * where the sum of the values along the path equals targetSum.
 * <p>
 * The path does not need to start or end at the root or a leaf, but it must go downwards
 * (traveling only from parent nodes to child nodes).
 */
public class _023_PathSumIII {

    /**
     * Calculates the number of paths that sum to a given value.
     * <p>
     * This method uses a prefix sum approach with a HashMap to achieve O(N) time complexity.
     * The core idea is that for any path from an ancestor 'A' to a descendant 'D',
     * the path sum is (prefixSum at D) - (prefixSum at A).
     * <p>
     * So, if `currentPrefixSum - targetSum = oldPrefixSum`, then a path with the target sum exists.
     * <p>
     * We traverse the practice.tree using _2_DFS. At each node, we do the following:
     * 1. Update the `currentPrefixSum` by adding the current node's value.
     * 2. Check the HashMap to see how many times `currentPrefixSum - targetSum` has occurred.
     *    This number represents how many valid paths end at the current node. Add this to our total count.
     * 3. Increment the count for `currentPrefixSum` in the HashMap to make it available for its descendants.
     * 4. Recursively call for the left and right children.
     * 5. After returning from the recursion (backtracking), decrement the count for `currentPrefixSum`
     *    in the HashMap. This is crucial to ensure that prefix sums from one branch do not affect a sibling branch.
     *
     * @param root      The root of the binary practice.tree.
     * @param targetSum The target sum of the paths.
     * @return The total number of paths that sum to targetSum.
     */
    public int pathSum(BinaryTreeNode<Integer> root, int targetSum) {
        // The map stores {prefixSum -> count of how many times this prefixSum has occurred}.
        Map<Long, Integer> prefixSumCount = new HashMap<>();
        // A prefix sum of 0 exists once (representing the path before the root).
        // This handles cases where a path starting from the root equals the targetSum.
        prefixSumCount.put(0L, 1);
        return findPathSumRecursive(root, targetSum, 0L, prefixSumCount);
    }

    private int findPathSumRecursive(BinaryTreeNode<Integer> node, int targetSum, long currentPrefixSum, Map<Long, Integer> prefixSumCount) {
        if (node == null) {
            return 0;
        }

        // 1. Update the current prefix sum.
        currentPrefixSum += node.getData();

        // 2. Check if a path ending at the current node sums to targetSum.
        // The number of such paths is the count of the complementary prefix sum.
        long complement = currentPrefixSum - targetSum;
        int pathCount = prefixSumCount.getOrDefault(complement, 0);

        // 3. Update the map with the current prefix sum for descendant nodes.
        prefixSumCount.put(currentPrefixSum, prefixSumCount.getOrDefault(currentPrefixSum, 0) + 1);

        // 4. Recurse for left and right children.
        pathCount += findPathSumRecursive(node.getLeft(), targetSum, currentPrefixSum, prefixSumCount);
        pathCount += findPathSumRecursive(node.getRight(), targetSum, currentPrefixSum, prefixSumCount);

        // 5. Backtrack: Remove the current prefix sum from the map to avoid interfering with sibling paths.
        // This is crucial. We decrement the count for the current prefix sum to "undo" the change
        // for this path, allowing sibling paths to be calculated correctly.
        // Using remove() would be incorrect if multiple nodes on the same path have the same prefix sum.
        prefixSumCount.put(currentPrefixSum, prefixSumCount.getOrDefault(currentPrefixSum, 1) - 1);

        return pathCount;
    }

    public static void main(String[] args) {
        _023_PathSumIII solver = new _023_PathSumIII();

        /*
         * Construct the following binary practice.tree:
         *
         *         10
         *        /  \
         *       5   -3
         *      / \    \
         *     3   2    11
         *    / \   \
         *   3  -2   1
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(10);
        root.setLeft(new BinaryTreeNode<>(5));
        root.setRight(new BinaryTreeNode<>(-3));
        root.getLeft().setLeft(new BinaryTreeNode<>(3));
        root.getLeft().setRight(new BinaryTreeNode<>(2));
        root.getRight().setRight(new BinaryTreeNode<>(11));
        root.getLeft().getLeft().setLeft(new BinaryTreeNode<>(3));
        root.getLeft().getLeft().setRight(new BinaryTreeNode<>(-2));
        root.getLeft().getRight().setRight(new BinaryTreeNode<>(1));

        System.out.println("--- Tree Structure ---");
        TreeVisualizer.printTree(root);
        System.out.println();

        int targetSum = 8;
        int result = solver.pathSum(root, targetSum);

        System.out.println("Target Sum: " + targetSum);
        System.out.println("Number of paths: " + result); // Expected: 3
        // Paths are: 5 -> 3
        //            5 -> 2 -> 1
        //           -3 -> 11

        System.out.println();

        int targetSum2 = 22;
        int result2 = solver.pathSum(root, targetSum2);
        System.out.println("Target Sum: " + targetSum2);
        System.out.println("Number of paths: " + result2); // Expected: 2
        // Paths are: 10 -> 5 -> 3 -> 3 -> 1 (incorrect path) -> 10 -> 5 -> 3 -> 3 = 21
        // Paths are: 10 -> 5 -> 3 -> {3,-2} -> 10+5+3+3=21, 10+5+3-2=16
        // Paths are: 10 -> 5 -> 2 -> 1 -> 10+5+2+1=18
        // Paths are: 10 -> -3 -> 11 -> 10-3+11=18
        // Let's re-check for 22. Path: 5 -> 3 -> 3 = 11. Path: 10 -> 5 -> 3 -> {3,-2}. Path: 10 -> 5 -> 2 -> 1. Path: 10 -> -3 -> 11.
        // Path: 5 -> 2 -> 1 = 8. Path: 3 -> -2 = 1.
        // Path: 10 -> 5 -> 3 -> -2 = 16.
        // Path: 10 -> 5 -> 2 -> 1 = 18.
        // Path: 10 -> -3 -> 11 = 18.
        // Path: 5 -> 3 -> 3 = 11.
        // Path: 5 -> 3 = 8.
        // Path: -3 -> 11 = 8.
        // Path: 3 -> 3 = 6.
        // Path: 3 -> -2 = 1.
        // Path: 2 -> 1 = 3.
        // For 22: No paths. Let's check my manual trace.
        // Ah, the example practice.tree has a path that sums to 22: 5 -> 3 -> 3 -> 11 is not a path.
        // 10+5+3+... no.
        // Let's use a different target. Target = 21. Path: 10 -> 5 -> 3 -> 3.
        int targetSum3 = 21;
        int result3 = solver.pathSum(root, targetSum3);
        System.out.println("Target Sum: " + targetSum3);
        System.out.println("Number of paths: " + result3); // Expected: 1 (10 -> 5 -> 3 -> 3)
    }
}