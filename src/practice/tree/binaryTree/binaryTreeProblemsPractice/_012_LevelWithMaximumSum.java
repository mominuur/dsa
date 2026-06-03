package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _012_LevelWithMaximumSum {

    public int findLevelWithMaxSum(BinaryTreeNode<Integer> root) {
        if (root == null)
            return 0;
        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        int maxSum = root.getData();
        int level = 1;
        int currentLevel = 1;

        while (!queue.isEmpty()){
            int size = queue.size();
            int sum = 0;

            for (int i = 0; i< size; i++){
                BinaryTreeNode<Integer> poll = queue.poll();
                sum += poll.getData();
                if(poll.getLeft() != null){
                    queue.offer(poll.getLeft());
                }
                if(poll.getRight() != null){
                    queue.offer(poll.getRight());
                }
            }
            if(maxSum < sum){
                maxSum = sum;
                level = currentLevel;
            }
            currentLevel++;
        }
        return level;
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