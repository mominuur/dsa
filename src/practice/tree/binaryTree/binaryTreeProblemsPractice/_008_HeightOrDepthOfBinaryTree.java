package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _008_HeightOrDepthOfBinaryTree {

    public int heightOfBinaryTreeRecursive(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return -1;
        }
        return 1 + Math.max(heightOfBinaryTreeRecursive(root.getLeft()), heightOfBinaryTreeRecursive(root.getRight()));
    }

    public int heightOfBinaryTreeIterative(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return -1;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        int height = -1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            height++;

            for (int i = 0; i < levelSize; i++) {
                BinaryTreeNode<Integer> poll = queue.poll();
                if (poll.getLeft() != null) {
                    queue.offer(poll.getLeft());
                }
                if (poll.getRight() != null) {
                    queue.offer(poll.getRight());
                }
            }
        }
        return height;
    }

    public static void main(String[] args) {
        _008_HeightOrDepthOfBinaryTree heightCalculator = new _008_HeightOrDepthOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Height: -1");
        System.out.println("Actual (Recursive): " + heightCalculator.heightOfBinaryTreeRecursive(null));
        System.out.println("Actual (Iterative): " + heightCalculator.heightOfBinaryTreeIterative(null));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        System.out.println("Expected Height: 0");
        System.out.println("Actual (Recursive): " + heightCalculator.heightOfBinaryTreeRecursive(root2));
        System.out.println("Actual (Iterative): " + heightCalculator.heightOfBinaryTreeIterative(root2));
        System.out.println();

        // --- Test Case 3: Complete Binary Tree ---
        /*
         *        1
         *       / \
         *      2   3
         *     / \
         *    4   5
         *  Height = 2 (longest path is 1 -> 2 -> 4 or 1 -> 2 -> 5)
         */
        System.out.println("--- Test Case 3: Complete Binary Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.setRight(new BinaryTreeNode<>(3));
        root3.getLeft().setLeft(new BinaryTreeNode<>(4));
        root3.getLeft().setRight(new BinaryTreeNode<>(5));
        System.out.println("Expected Height: 2");
        System.out.println("Actual (Recursive): " + heightCalculator.heightOfBinaryTreeRecursive(root3));
        System.out.println("Actual (Iterative): " + heightCalculator.heightOfBinaryTreeIterative(root3));
        System.out.println();

        // --- Test Case 4: Right-Skewed Tree ---
        /*
         *        1
         *         \
         *          2
         *           \
         *            3
         *             \
         *              4
         *  Height = 3 (longest path is 1 -> 2 -> 3 -> 4)
         */
        System.out.println("--- Test Case 4: Right-Skewed Tree ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(1);
        root4.setRight(new BinaryTreeNode<>(2));
        root4.getRight().setRight(new BinaryTreeNode<>(3));
        root4.getRight().getRight().setRight(new BinaryTreeNode<>(4));
        System.out.println("Expected Height: 3");
        System.out.println("Actual (Recursive): " + heightCalculator.heightOfBinaryTreeRecursive(root4));
        System.out.println("Actual (Iterative): " + heightCalculator.heightOfBinaryTreeIterative(root4));
        System.out.println();

        // --- Test Case 5: General Unbalanced Tree ---
        /*
         *        10
         *       /  \
         *      20   30
         *     /      \
         *    40       50
         *   /
         *  60
         *  Height = 3 (longest path is 10 -> 20 -> 40 -> 60)
         */
        System.out.println("--- Test Case 5: General Unbalanced Tree ---");
        BinaryTreeNode<Integer> root5 = new BinaryTreeNode<>(10);
        root5.setLeft(new BinaryTreeNode<>(20));
        root5.setRight(new BinaryTreeNode<>(30));
        root5.getLeft().setLeft(new BinaryTreeNode<>(40));
        root5.getRight().setRight(new BinaryTreeNode<>(50));
        root5.getLeft().getLeft().setLeft(new BinaryTreeNode<>(60));
        System.out.println("Expected Height: 3");
        System.out.println("Actual (Recursive): " + heightCalculator.heightOfBinaryTreeRecursive(root5));
        System.out.println("Actual (Iterative): " + heightCalculator.heightOfBinaryTreeIterative(root5));
        System.out.println();
    }
}