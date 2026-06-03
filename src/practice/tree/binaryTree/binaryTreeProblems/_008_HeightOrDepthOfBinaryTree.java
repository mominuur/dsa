package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * This class provides methods to calculate the height (or depth) of a binary tree.
 * The height of a binary tree is the number of edges on the longest path from the root node
 * to a leaf node.
 * - An empty tree has a height of -1.
 * - A tree with a single node has a height of 0.
 */
public class _008_HeightOrDepthOfBinaryTree {

    /**
     * Calculates the height of a binary tree using a recursive approach (Post-Order Traversal).
     * The height of a node is 1 + the maximum height of its left and right subtrees.
     *
     * @param root The root of the binary tree.
     * @return The height of the tree. Returns -1 for an empty tree.
     */
    public int heightOfBinaryTreeRecursive(BinaryTreeNode<Integer> root) {
        // Base case: If the tree is empty, its height is -1.
        if (root == null) {
            return -1;
        }
        // Recursively find the height of the left and right subtrees.
        int leftHeight = heightOfBinaryTreeRecursive(root.getLeft());
        int rightHeight = heightOfBinaryTreeRecursive(root.getRight());

        // The height of the tree rooted at the current node is 1 (for the current level)
        // plus the maximum height of its two children.
        return (1 + Math.max(leftHeight, rightHeight));
    }

    /**
     * Calculates the height of a binary tree using an iterative approach (Level-Order Traversal).
     * This method uses a queue and a special marker (null) to count the levels.
     *
     * @param root The root of the binary tree.
     * @return The height of the tree. Returns -1 for an empty tree.
     */
    public int heightOfBinaryTreeIterative(BinaryTreeNode<Integer> root) {
        int height = -1;
        if (root == null) {
            return height;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        // Add the root to start the traversal.
        queue.offer(root);
        // Add a null marker to signify the end of the first level (level 0).
        queue.offer(null);

        while (!queue.isEmpty()) {
            BinaryTreeNode<Integer> poll = queue.poll();

            if (poll != null) {
                // If the current node is not null, add its children to the queue.
                if (poll.getLeft() != null) {
                    queue.offer(poll.getLeft());
                }
                if (poll.getRight() != null) {
                    queue.offer(poll.getRight());
                }
            } else {
                // If the polled item is null, it means we have finished traversing a level.
                height++;
                // If the queue is not empty, it means there are more levels to process.
                // Add another null marker to signify the end of the next level.
                if (!queue.isEmpty()) {
                    queue.offer(null);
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