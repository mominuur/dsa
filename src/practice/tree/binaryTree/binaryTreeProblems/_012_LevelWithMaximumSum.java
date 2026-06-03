package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import java.util.LinkedList;
import java.util.Queue;

public class _012_LevelWithMaximumSum {

    /**
     * Finds the level in a binary tree that has the maximum sum of node values.
     * The method uses a level-order traversal (_1_BFS) to iterate through each level,
     * calculate the sum of its nodes, and track the level with the highest sum found so far.
     *
     * @param root The root of the binary practice.tree.
     * @return The level number (1-indexed) with the maximum sum. Returns 0 for an empty practice.tree.
     */
    public int findLevelWithMaxSum(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return 0;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);

        int maxSum = Integer.MIN_VALUE;
        int maxLevel = 0;
        int currentLevel = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int currentSum = 0;

            // Process all nodes at the current level
            for (int i = 0; i < levelSize; i++) {
                BinaryTreeNode<Integer> currentNode = queue.poll();
                currentSum += currentNode.getData();

                if (currentNode.getLeft() != null) {
                    queue.offer(currentNode.getLeft());
                }
                if (currentNode.getRight() != null) {
                    queue.offer(currentNode.getRight());
                }
            }

            // After processing the level, check if its sum is the new maximum
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxLevel = currentLevel;
            }

            currentLevel++;
        }

        return maxLevel;
    }

    public static void main(String[] args) {
        _012_LevelWithMaximumSum maxSumFinder = new _012_LevelWithMaximumSum();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Level: 0");
        System.out.println("Actual Level: " + maxSumFinder.findLevelWithMaxSum(null));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(100);
        System.out.println("Expected Level: 1");
        System.out.println("Actual Level: " + maxSumFinder.findLevelWithMaxSum(root2));
        System.out.println();

        // --- Test Case 3: General Tree ---
        /*
         *        1         (Sum: 1)
         *       / \
         *      2   3       (Sum: 5)
         *     / \ / \
         *    4  5 6  7     (Sum: 22) -> Max Sum Level
         *   /
         *  8             (Sum: 8)
         */
        System.out.println("--- Test Case 3: General Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.setRight(new BinaryTreeNode<>(3));
        root3.getLeft().setLeft(new BinaryTreeNode<>(4));
        root3.getLeft().setRight(new BinaryTreeNode<>(5));
        root3.getRight().setLeft(new BinaryTreeNode<>(6));
        root3.getRight().setRight(new BinaryTreeNode<>(7));
        root3.getLeft().getLeft().setLeft(new BinaryTreeNode<>(8));
        System.out.println("Expected Level: 3");
        System.out.println("Actual Level: " + maxSumFinder.findLevelWithMaxSum(root3));
        System.out.println();

        // --- Test Case 4: Tree with Negative Values ---
        /*
         *        -10       (Sum: -10)
         *       /   \
         *      9     20    (Sum: 29) -> Max Sum Level
         *     / \   /  \
         *   -15 -7 -5  -4  (Sum: -31)
         */
        System.out.println("--- Test Case 4: Tree with Negative Values ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(-10);
        root4.setLeft(new BinaryTreeNode<>(9));
        root4.setRight(new BinaryTreeNode<>(20));
        root4.getLeft().setLeft(new BinaryTreeNode<>(-15));
        root4.getLeft().setRight(new BinaryTreeNode<>(-7));
        root4.getRight().setLeft(new BinaryTreeNode<>(-5));
        root4.getRight().setRight(new BinaryTreeNode<>(-4));
        System.out.println("Expected Level: 2");
        System.out.println("Actual Level: " + maxSumFinder.findLevelWithMaxSum(root4));
        System.out.println();
    }
}