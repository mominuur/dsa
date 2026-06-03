package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;

public class _450_DeleteNodeInBST {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.val > key) {
            root.left = deleteNode(root.left, key);
        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
        } else {
            // Node to be deleted found
            // Case 1 & 2: Node with one or zero children
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                // Case 3: Node with two children
                // Find the inorder successor (smallest in the right subtree)
                TreeNode minNode = findMin(root.right);
                // Copy the inorder successor's content to this node
                root.val = minNode.val;
                // Delete the inorder successor
                root.right = deleteNode(root.right, minNode.val);
            }
        }
        return root;
    }
    private TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
}
