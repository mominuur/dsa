package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * Give an algorithm for printing the level order data in reverse order. For example,
 * the output for the below practice.tree should be: 4 5 6 7 2 3 1
 */
public class _004_LevelOrderInReverse {
    public void levelOrderInReverse(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            BinaryTreeNode<Integer> temp = queue.poll();

            // The key change: Process the right child before the left child.
            // This ensures that when we pop from the stack, we get the correct
            // reverse level order.
            if (temp.getRight() != null) {
                queue.offer(temp.getRight());
            }
            if (temp.getLeft() != null) {
                queue.offer(temp.getLeft());
            }

            // Push the current node's data onto the stack.
            stack.push(temp.getData());
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    public static void main(String[] args) {
        _004_LevelOrderInReverse traverser = new _004_LevelOrderInReverse();

        // --- Test Case 1: The example practice.tree from the Javadoc ---
        /*
         *         1
         *        / \
         *       2   3
         *      / \ / \
         *     4  5 6  7
         */
        System.out.println("--- Test Case 1: Example Tree ---");
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));
        root.getRight().setLeft(new BinaryTreeNode<>(6));
        root.getRight().setRight(new BinaryTreeNode<>(7));

        System.out.println("Expected output: 4 5 6 7 2 3 1 ");
        System.out.print("Actual output:   ");
        traverser.levelOrderInReverse(root);
        System.out.println("\n");

        // --- Test Case 2: Null practice.tree ---
        /*
         * Tree: null
         */
        System.out.println("--- Test Case 2: Null Tree ---");
        System.out.println("Expected output: (no output)");
        System.out.print("Actual output:   ");
        traverser.levelOrderInReverse(null);
        System.out.println("\n");

        // --- Test Case 3: Single node practice.tree ---
        /*
         * Tree: 100
         */
        System.out.println("--- Test Case 3: Single Node Tree ---");
        BinaryTreeNode<Integer> singleNode = new BinaryTreeNode<>(100);
        System.out.println("Expected output: 100 ");
        System.out.print("Actual output:   ");
        traverser.levelOrderInReverse(singleNode);
        System.out.println("\n");

        // --- Test Case 4: Left-skewed practice.tree ---
        /*
         *         10
         *        /
         *       20
         *      /
         *     30
         */
        System.out.println("--- Test Case 4: Left-Skewed Tree ---");
        BinaryTreeNode<Integer> leftSkewed = new BinaryTreeNode<>(10);
        leftSkewed.setLeft(new BinaryTreeNode<>(20));
        leftSkewed.getLeft().setLeft(new BinaryTreeNode<>(30));
        System.out.println("Expected output: 30 20 10 ");
        System.out.print("Actual output:   ");
        traverser.levelOrderInReverse(leftSkewed);
        System.out.println();
    }
}