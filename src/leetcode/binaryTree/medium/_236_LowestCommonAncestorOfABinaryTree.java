package leetcode.binaryTree.medium; // Defines the package for this class.

import leetcode.binaryTree.TreeNode; // Imports the shared TreeNode class.

/**
 * LeetCode 236: Lowest Common Ancestor of a Binary Tree
 * <p>
 * Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.
 * According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q
 * as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”
 * <p>
 * Link: <a href="https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/">...</a>
 */
public class _236_LowestCommonAncestorOfABinaryTree { // Declares the public class for the solution.

    /**
     * Finds the lowest common ancestor of two nodes in a binary tree using recursion.
     *
     * @param root The root of the binary tree.
     * @param p    The first node.
     * @param q    The second node.
     * @return The lowest common ancestor node.
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: if the current node is null, we've reached the end of a branch.
        if (root == null) {
            // Return null because the target nodes were not found here.
            return null;
        }
        // Base case: if the current node is one of the target nodes (p or q).
        if (root == p || root == q) {
            // Return the current node as it is a potential LCA.
            return root;
        }

        // Recursively search for p and q in the left subtree.
        TreeNode leftLCA = lowestCommonAncestor(root.left, p, q);
        // Recursively search for p and q in the right subtree.
        TreeNode rightLCA = lowestCommonAncestor(root.right, p, q);

        // If both left and right subtrees returned a non-null node.
        if (leftLCA != null && rightLCA != null) {
            // This means p was found in one subtree and q in the other, so the current root is their LCA.
            return root;
        }

        // If only the left subtree returned a non-null node.
        if (leftLCA != null) {
            // This means both p and q are in the left subtree, so pass the result up.
            return leftLCA;
        } else { // If only the right subtree returned a non-null node (or both were null).
            // This means both p and q are in the right subtree, or neither are in this tree.
            return rightLCA; // Pass the result from the right subtree up.
        }
    }

    public static void main(String[] args) { // Main method for testing the solution.
        _236_LowestCommonAncestorOfABinaryTree solution = new _236_LowestCommonAncestorOfABinaryTree(); // Create an instance of the solution class.

        // Create the nodes for the tree.
        TreeNode root = new TreeNode(3); // Root node.
        TreeNode node5 = new TreeNode(5); // Node with value 5.
        TreeNode node1 = new TreeNode(1); // Node with value 1.
        TreeNode node6 = new TreeNode(6); // Node with value 6.
        TreeNode node2 = new TreeNode(2); // Node with value 2.
        TreeNode node0 = new TreeNode(0); // Node with value 0.
        TreeNode node8 = new TreeNode(8); // Node with value 8.
        TreeNode node7 = new TreeNode(7); // Node with value 7.
        TreeNode node4 = new TreeNode(4); // Node with value 4.

        // Assemble the tree structure.
        root.left = node5; // Set left child of root.
        root.right = node1; // Set right child of root.
        node5.left = node6; // Set left child of node 5.
        node5.right = node2; // Set right child of node 5.
        node1.left = node0; // Set left child of node 1.
        node1.right = node8; // Set right child of node 1.
        node2.left = node7; // Set left child of node 2.
        node2.right = node4; // Set right child of node 2.

        // Test Case 1: Find LCA of nodes 5 and 1.
        TreeNode lca1 = solution.lowestCommonAncestor(root, node5, node1); // Call the method.
        System.out.println("LCA of 5 and 1 is: " + lca1.val); // Print the result. Expected: 3.

        // Test Case 2: Find LCA of nodes 5 and 4.
        TreeNode lca2 = solution.lowestCommonAncestor(root, node5, node4); // Call the method.
        System.out.println("LCA of 5 and 4 is: " + lca2.val); // Print the result. Expected: 5.
    }
}
