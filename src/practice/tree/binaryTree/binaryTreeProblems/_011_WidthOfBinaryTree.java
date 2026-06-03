package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import java.util.LinkedList;
import java.util.Queue;

public class _011_WidthOfBinaryTree {

    /**
     * Calculates the maximum width of a binary practice.tree.
     * The width of a tree is the maximum number of nodes at any single level.
     * This implementation uses a level-order traversal (_1_BFS) to find the width.

     * @param root The root of the binary practice.tree.
     * @return The maximum width of the practice.tree. Returns 0 for a null practice.tree.
     */
    public int getMaxWidth(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return 0;
        }

        int maxWidth = 0;
        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            maxWidth = Math.max(maxWidth, levelSize);

            for (int i = 0; i < levelSize; i++) {
                BinaryTreeNode<Integer> currentNode = queue.poll();

                if (currentNode.getLeft() != null) {
                    queue.offer(currentNode.getLeft());
                }
                if (currentNode.getRight() != null) {
                    queue.offer(currentNode.getRight());
                }
            }
        }
        return maxWidth;
    }

    public static void main(String[] args) {
        _011_WidthOfBinaryTree widthFinder = new _011_WidthOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Width: 0");
        System.out.println("Actual Width: " + widthFinder.getMaxWidth(null));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        System.out.println("Expected Width: 1");
        System.out.println("Actual Width: " + widthFinder.getMaxWidth(root2));
        System.out.println();

        // --- Test Case 3: Complete Binary Tree ---
        /*
         *        1
         *       / \
         *      2   3
         *     / \ / \
         *    4  5 6  7  (Max Width = 4)
         */
        System.out.println("--- Test Case 3: Complete Binary Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.setRight(new BinaryTreeNode<>(3));
        root3.getLeft().setLeft(new BinaryTreeNode<>(4));
        root3.getLeft().setRight(new BinaryTreeNode<>(5));
        root3.getRight().setLeft(new BinaryTreeNode<>(6));
        root3.getRight().setRight(new BinaryTreeNode<>(7));
        System.out.println("Expected Width: 4");
        System.out.println("Actual Width: " + widthFinder.getMaxWidth(root3));
        System.out.println();

        // --- Test Case 4: Skewed Tree ---
        /*
         *        1
         *       /
         *      2
         *       \
         *        3
         *       /
         *      4
         * (Max Width = 1)
         */
        System.out.println("--- Test Case 4: Skewed Tree ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(1);
        root4.setLeft(new BinaryTreeNode<>(2));
        root4.getLeft().setRight(new BinaryTreeNode<>(3));
        root4.getLeft().getRight().setLeft(new BinaryTreeNode<>(4));
        System.out.println("Expected Width: 1");
        System.out.println("Actual Width: " + widthFinder.getMaxWidth(root4));
        System.out.println();

        // --- Test Case 5: General Tree ---
        /*
         *            1
         *           / \
         *          2   3
         *         /     \
         *        4       5
         *       / \       \
         *      6   7       8 (Max Width = 3 at this level)
         */
        System.out.println("--- Test Case 5: General Tree ---");
        BinaryTreeNode<Integer> root5 = new BinaryTreeNode<>(1);
        root5.setLeft(new BinaryTreeNode<>(2));
        root5.setRight(new BinaryTreeNode<>(3));
        root5.getLeft().setLeft(new BinaryTreeNode<>(4));
        root5.getRight().setRight(new BinaryTreeNode<>(5));
        root5.getLeft().getLeft().setLeft(new BinaryTreeNode<>(6));
        root5.getLeft().getLeft().setRight(new BinaryTreeNode<>(7));
        root5.getRight().getRight().setRight(new BinaryTreeNode<>(8));
        System.out.println("Expected Width: 3");
        System.out.println("Actual Width: " + widthFinder.getMaxWidth(root5));
        System.out.println();
    }
}