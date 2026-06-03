package leetcode.binaryTree.hard;

import leetcode.binaryTree.TreeNode;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 105: Construct Binary Tree from Preorder and Inorder Traversal
 * <p>
 * Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the binary tree.
 * <p>
 * Link: <a href="https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/"></a>
 */
public class _0105_ConstructBinaryTreeFromPreorderAndInorderTraversal {

    private int preorderIndex;
    private Map<Integer, Integer> inorderMap;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length == 0 || inorder.length == 0) {
            return null;
        }

        preorderIndex = 0;
        inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return buildTreeHelper(preorder, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] preorder, int inorderLeft, int inorderRight) {
        // Base case: if there are no elements to construct the tree
        if (inorderLeft > inorderRight) {
            return null;
        }

        // The first element in the current preorder is the root
        int rootValue = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootValue);

        // Find the root's index in inorder to separate left and right subtrees
        int inorderRootIndex = inorderMap.get(rootValue);

        // Recursively build the left subtree
        // The left subtree is formed by elements to the left of the root in the inorder traversal
        root.left = buildTreeHelper(preorder, inorderLeft, inorderRootIndex - 1);

        // Recursively build the right subtree
        // The right subtree is formed by elements to the right of the root in the inorder traversal
        root.right = buildTreeHelper(preorder, inorderRootIndex + 1, inorderRight);

        return root;
    }

    // Helper method to print the tree in-order for verification
    public static void printInOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        printInOrder(node.left);
        System.out.print(node.val + " ");
        printInOrder(node.right);
    }

    public static void main(String[] args) {
        _0105_ConstructBinaryTreeFromPreorderAndInorderTraversal solution = new _0105_ConstructBinaryTreeFromPreorderAndInorderTraversal();

        // Test Case 1
        int[] preorder1 = {3, 9, 20, 15, 7};
        int[] inorder1 = {9, 3, 15, 20, 7};
        TreeNode root1 = solution.buildTree(preorder1, inorder1);
        System.out.print("Test Case 1 Constructed Tree (Inorder): ");
        printInOrder(root1); // Expected output should match inorder1
        System.out.println();

        // Test Case 2
        int[] preorder2 = {-1};
        int[] inorder2 = {-1};
        TreeNode root2 = solution.buildTree(preorder2, inorder2);
        System.out.print("Test Case 2 Constructed Tree (Inorder): ");
        printInOrder(root2); // Expected output should match inorder2
        System.out.println();
    }
}
