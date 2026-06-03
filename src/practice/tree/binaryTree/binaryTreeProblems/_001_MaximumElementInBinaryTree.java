package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

public class _001_MaximumElementInBinaryTree {
    /**
     * Finds the maximum element in a binary practice.tree using recursion.
     *
     * @param root The root of the binary practice.tree.
     * @return The maximum value in the practice.tree, or Integer.MIN_VALUE if the practice.tree is empty.
     */
    public int findMax(BinaryTreeNode<Integer> root){
        // Base Case: If the practice.tree/subtree is empty, return the smallest possible integer value.
        if(root == null){
            return Integer.MIN_VALUE;
        }

        // Recursively find the maximum value in the left and right subtrees.
        int leftMax = findMax(root.getLeft());
        int rightMax = findMax(root.getRight());

        // The overall maximum is the largest of the root's value, the left subtree's max, and the right subtree's max.
        return Math.max(root.getData(), Math.max(leftMax, rightMax));
    }

    public static void main(String[] args) {
        _001_MaximumElementInBinaryTree finder = new _001_MaximumElementInBinaryTree();

        // Test Case 1: A standard, multi-level practice.tree
        //        10
        //       /  \
        //      5    20
        //     / \   / \
        //    2   8 15  25  <- Max value
        BinaryTreeNode<Integer> root1 = new BinaryTreeNode<>(10);
        root1.setLeft(new BinaryTreeNode<>(5));
        root1.setRight(new BinaryTreeNode<>(20));
        root1.getLeft().setLeft(new BinaryTreeNode<>(2));
        root1.getLeft().setRight(new BinaryTreeNode<>(8));
        root1.getRight().setLeft(new BinaryTreeNode<>(15));
        root1.getRight().setRight(new BinaryTreeNode<>(25));
        System.out.println("Test Case 1: Standard Tree");
        System.out.println("Expected: 25, Actual: " + finder.findMax(root1));
        System.out.println("--------------------");

        // Test Case 2: Empty practice.tree (null root)
        System.out.println("Test Case 2: Empty Tree");
        System.out.println("Expected: " + Integer.MIN_VALUE + ", Actual: " + finder.findMax(null));
        System.out.println("--------------------");

        // Test Case 3: Tree with a single node
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(100);
        System.out.println("Test Case 3: Single Node Tree");
        System.out.println("Expected: 100, Actual: " + finder.findMax(root3));
        System.out.println("--------------------");

        // Test Case 4: Tree with negative numbers
        //        -5
        //       /  \
        //     -10  -2
        //         /
        //        -1  <- Max value
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(-5);
        root4.setLeft(new BinaryTreeNode<>(-10));
        root4.setRight(new BinaryTreeNode<>(-2));
        root4.getRight().setLeft(new BinaryTreeNode<>(-1));
        System.out.println("Test Case 4: Tree with Negative Numbers");
        System.out.println("Expected: -1, Actual: " + finder.findMax(root4));
        System.out.println("--------------------");
    }
}