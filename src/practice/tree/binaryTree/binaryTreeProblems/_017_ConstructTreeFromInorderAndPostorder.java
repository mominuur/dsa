package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.HashMap;
import java.util.Map;

/**
 * This class provides a method to construct a binary tree from its postorder and inorder traversals.
 */
public class _017_ConstructTreeFromInorderAndPostorder {

    /**
     * Public method to start the tree construction.
     *
     * @param inorder   The inorder traversal of the tree.
     * @param postorder The postorder traversal of the tree.
     * @return The root of the constructed binary tree.
     */
    public BinaryTreeNode<Integer> buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || postorder == null || inorder.length != postorder.length) {
            return null;
        }

        // Create a map for quick lookups of inorder element indices.
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        // Use an array to hold the postorder index, so it can be passed by reference (mutably).
        // Start from the last element of postorder, which is the root.
        int[] postIndex = {postorder.length - 1};

        return buildTreeHelper(postorder, 0, inorder.length - 1, postIndex, inorderMap);
    }

    /**
     * Recursive helper function to construct the tree.
     *
     * @param postorder  The postorder traversal array.
     * @param inStart    The starting index of the current segment in the inorder traversal.
     * @param inEnd      The ending index of the current segment in the inorder traversal.
     * @param postIndex  A reference to the current index in the postorder array.
     * @param inorderMap A map of inorder values to their indices.
     * @return The root of the constructed subtree.
     */
    private BinaryTreeNode<Integer> buildTreeHelper(int[] postorder, int inStart, int inEnd, int[] postIndex, Map<Integer, Integer> inorderMap) {
        // Base case: If the current inorder segment is empty, there's no subtree to build.
        if (inStart > inEnd) {
            return null;
        }

        // The current root's value is the next element from the end of the postorder traversal.
        int rootValue = postorder[postIndex[0]--];
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(rootValue);

        // Find the index of the root in the current inorder segment.
        int inIndex = inorderMap.get(rootValue);

        // CRUCIAL: Build the right subtree first for postorder traversal.
        // This is because the postorder array processes the right subtree's nodes
        // immediately before the current root.
        root.setRight(buildTreeHelper(postorder, inIndex + 1, inEnd, postIndex, inorderMap));
        root.setLeft(buildTreeHelper(postorder, inStart, inIndex - 1, postIndex, inorderMap));

        return root;
    }

    public static void main(String[] args) {
        _017_ConstructTreeFromInorderAndPostorder constructor = new _017_ConstructTreeFromInorderAndPostorder();

        // --- Test Case 1: General Tree ---
        /*
         * Corresponding Tree:
         *         3
         *        / \
         *       9  20
         *         /  \
         *        15   7
         */
        System.out.println("--- Test Case 1: General Tree ---");
        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};
        BinaryTreeNode<Integer> root1 = constructor.buildTree(inorder, postorder);
        TreeVisualizer.printTree(root1);
        System.out.println();

        // --- Test Case 2: Left-skewed tree ---
        /*
         * Corresponding Tree:
         *         1
         *        /
         *       2
         *      /
         *     3
         *    /
         *   4
         */
        System.out.println("--- Test Case 2: Left-Skewed Tree ---");
        int[] inorder2 = {4, 3, 2, 1};
        int[] postorder2 = {4, 3, 2, 1};
        BinaryTreeNode<Integer> root2 = constructor.buildTree(inorder2, postorder2);
        TreeVisualizer.printTree(root2);
        System.out.println();

        // --- Test Case 3: Right-skewed tree ---
        /*
         * Corresponding Tree:
         *         1
         *          \
         *           2
         *            \
         *             3
         *              \
         *               4
         */
        System.out.println("--- Test Case 3: Right-Skewed Tree ---");
        int[] inorder3 = {1, 2, 3, 4};
        int[] postorder3 = {4, 3, 2, 1};
        BinaryTreeNode<Integer> root3 = constructor.buildTree(inorder3, postorder3);
        TreeVisualizer.printTree(root3);
        System.out.println();
    }
}