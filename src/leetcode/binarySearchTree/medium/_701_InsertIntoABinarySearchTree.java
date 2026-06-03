package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;

/**
 * Given the root node of a binary search tree (BST) and a value to be inserted into the tree, insert the value into the BST.
 * Return the root node of the BST after the insertion. It is guaranteed that the new value does not exist in the original BST.
 *
 * Note that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion.
 * You can return any of them.
 *
 * For example,
 *
 * Given the tree:
 *         4
 *        / \
 *       2   7
 *      / \
 *     1   3
 *
 * And the value to insert: 5
 *
 * You can return this binary search tree:
 *
 *          4
 *        /   \
 *       2     7
 *      / \   /
 *     1   3 5
 *
 * This tree is also valid:
 *
 *          5
 *        /   \
 *       2     7
 *      / \
 *     1   3
 *          \
 *           4
 */
public class _701_InsertIntoABinarySearchTree {

    public TreeNode insertIntoBST(TreeNode root, int val) {
        // If the tree is empty, create a new node and return it as the new root.
        if (root == null) {
            return new TreeNode(val);
        }

        // If the value to be inserted is less than the root's value,
        // then it belongs in the left subtree.
        if (val < root.val) {
            // Recursively call insertIntoBST on the left subtree.
            // The returned node (which could be the same left child or a new node if the left child was null)
            // is assigned as the new left child of the root.
            root.left = insertIntoBST(root.left, val);
        } else {
            // If the value to be inserted is greater than the root's value,
            // then it belongs in the right subtree.
            // Recursively call insertIntoBST on the right subtree.
            // The returned node is assigned as the new right child of the root.
            root.right = insertIntoBST(root.right, val);
        }

        // Return the (possibly modified) root node.
        return root;
    }
}
