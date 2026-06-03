package leetcode.binaryTree.hard;

import leetcode.binaryTree.TreeNode;

/**
 * LeetCode 124: Binary Tree Maximum Path Sum
 * <p>
 * A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them.
 * A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.
 * The path sum of a path is the sum of the node's values in the path.
 * Given the root of a binary tree, return the maximum path sum of any non-empty path.
 * <p>
 * Link: <a href="https://leetcode.com/problems/binary-tree-maximum-path-sum/"></a>
 */
public class _0124_BinaryTreeMaximumPathSum {

    private int maxSum = Integer.MIN_VALUE;

    /**
     * Finds the maximum path sum in a binary tree.
     *
     * @param root The root of the binary tree.
     * @return The maximum path sum.
     */
    public int maxPathSum(TreeNode root) {
        maxPathDown(root);
        return maxSum;
    }

    /**
     * Helper function that computes the maximum path sum starting from the node and going downwards.
     * It also updates the global maximum path sum that can be formed at the current node (as the "peak" of the path).
     *
     * @param node The current node in the traversal.
     * @return The maximum path sum that can be extended upwards from the current node.
     */
    private int maxPathDown(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Recursively get the max path sum from left and right subtrees.
        // We take Math.max(0, ...) because we don't want to include paths with negative sums.
        int leftSum = Math.max(0, maxPathDown(node.left));
        int rightSum = Math.max(0, maxPathDown(node.right));

        // Update the global maximum path sum.
        // This is the case where the current node is the root of the path.
        maxSum = Math.max(maxSum, node.val + leftSum + rightSum);

        // Return the maximum path sum that can be extended to the parent.
        // This path can only go through the current node and one of its children.
        return node.val + Math.max(leftSum, rightSum);
    }

    public static void main(String[] args) {
        _0124_BinaryTreeMaximumPathSum solution = new _0124_BinaryTreeMaximumPathSum();

        // Test Case 1
        //       1
        //      / \
        //     2   3
        TreeNode root1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println("Test Case 1 Max Path Sum: " + solution.maxPathSum(root1)); // Expected: 6
        
        // Reset for the next test case
        solution.maxSum = Integer.MIN_VALUE;

        // Test Case 2
        //    -10
        //    / \
        //   9  20
        //     /  \
        //    15   7
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20, new TreeNode(15), new TreeNode(7));
        System.out.println("Test Case 2 Max Path Sum: " + solution.maxPathSum(root2)); // Expected: 42
        
        // Reset for the next test case
        solution.maxSum = Integer.MIN_VALUE;

        // Test Case 3: A single node
        TreeNode root3 = new TreeNode(5);
        System.out.println("Test Case 3 (Single Node) Max Path Sum: " + solution.maxPathSum(root3)); // Expected: 5
    }
}
