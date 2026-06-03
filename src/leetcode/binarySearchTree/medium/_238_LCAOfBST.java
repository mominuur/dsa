package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;

/**
 * This class finds the Lowest Common Ancestor (LCA) of two nodes in a Binary Search Tree (BST).
 */
public class _238_LCAOfBST {

    /**
     * Given a binary search tree (BST), find the lowest common ancestor (LCA) of two given nodes in the BST.
     *
     * According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q
     * as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”
     *
     * @param root The root of the binary search tree.
     * @param p The first node.
     * @param q The second node.
     * @return The lowest common ancestor node of nodes p and q.
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: if the root is null, we've reached the end of a branch without finding the LCA.
        if (root == null) {
            return null;
        }

        // If both p and q are smaller than the root, then the LCA must be in the left subtree.
        if (Math.max(p.val, q.val) < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }
        // If both p and q are larger than the root, then the LCA must be in the right subtree.
        if (Math.min(p.val, q.val) > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        // If one node is smaller and the other is larger than the root, or one of them is the root,
        // then the root is the LCA. This is because the paths to p and q diverge at this node.
        return root;
    }
}
