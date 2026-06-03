package leetcode.binaryTree.medium;

import leetcode.binaryTree.TreeNode;

/**
 * LeetCode 543: Diameter of Binary Tree
 * <p>
 * Given the root of a binary practice.tree, return the length of the diameter of the practice.tree.
 * The diameter of a binary practice.tree is the length of the longest path between any two nodes in a practice.tree.
 * This path may or may not pass through the root.
 * The length of a path between two nodes is represented by the number of edges between them.
 * <p>
 * Link: <a href="https://leetcode.com/problems/diameter-of-binary-tree/"></a>
 */
public class _0543_DiameterOfBinaryTree {

    private int diameter = 0;

    /**
     * Calculates the diameter of a binary practice.tree.
     * This method initializes the diameter calculation and calls a helper function.
     *
     * @param root The root of the binary practice.tree.
     * @return The diameter of the practice.tree.
     */
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    /**
     * Helper function to compute the height of a subtree and update the diameter.
     * It recursively calculates the height of the left and right subtrees.
     * The diameter at the current node is the sum of the heights of its left and right subtrees.
     * This value is compared with the global maximum diameter.
     * The function returns the height of the current subtree to its caller.
     *
     * @param node The current node.
     * @return The height of the subtree rooted at the given node.
     */
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        // The diameter at this node is the sum of the heights of the left and right subtrees.
        // We update the overall maximum diameter found so far.
        diameter = Math.max(diameter, leftHeight + rightHeight);

        // The height of the current node is the max of its subtrees' heights plus one.
        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {
        _0543_DiameterOfBinaryTree solution = new _0543_DiameterOfBinaryTree();

        // Test Case 1
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        System.out.println("Test Case 1 Diameter: " + solution.diameterOfBinaryTree(root1)); // Expected: 3

        // Reset diameter for the next test case
        solution.diameter = 0;

        // Test Case 2
        //       1
        //      /
        //     2
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        System.out.println("Test Case 2 Diameter: " + solution.diameterOfBinaryTree(root2)); // Expected: 1
        
        // Reset diameter for the next test case
        solution.diameter = 0;
        
        // Test Case 3: Empty Tree
        System.out.println("Test Case 3 (Empty Tree) Diameter: " + solution.diameterOfBinaryTree(null)); // Expected: 0
    }
}
