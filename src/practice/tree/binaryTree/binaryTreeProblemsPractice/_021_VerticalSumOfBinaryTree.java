package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * This class provides a method to find the vertical sum of a binary practice.tree.
 * The vertical sum is the sum of all nodes that are at the same horizontal distance from the root.
 * The horizontal distance of the root is 0, the left child is -1, and the right child is +1.
 */
public class _021_VerticalSumOfBinaryTree {

    private Map<Integer, Double> verticalSum(BinaryTreeNode<Integer> root) {
        if(root == null){
            return new HashMap<>();
        }
        Map<Integer, Double> map = new TreeMap<>();
        verticalSumUtil(root, map, 0);
        return map;
    }

    private void verticalSumUtil(BinaryTreeNode<Integer> root, Map<Integer, Double> map, int hDistance) {
        if(root == null){
            return;
        }
        map.put(hDistance, map.getOrDefault(0, 0.0) + root.getData().doubleValue());
        verticalSumUtil(root.getLeft(), map, hDistance - 1);
        verticalSumUtil(root.getRight(), map, hDistance + 1);
    }


    public static void main(String[] args) {
        _021_VerticalSumOfBinaryTree verticalSumFinder = new _021_VerticalSumOfBinaryTree();

        /*
         * Construct the following binary practice.tree:
         *
         *         1
         *        / \
         *       2   3
         *      / \ / \
         *     4   5 6   7
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        BinaryTreeNode<Integer> node2 = new BinaryTreeNode<>(2);
        BinaryTreeNode<Integer> node3 = new BinaryTreeNode<>(3);
        BinaryTreeNode<Integer> node4 = new BinaryTreeNode<>(4);
        BinaryTreeNode<Integer> node5 = new BinaryTreeNode<>(5);
        BinaryTreeNode<Integer> node6 = new BinaryTreeNode<>(6);
        BinaryTreeNode<Integer> node7 = new BinaryTreeNode<>(7);

        root.setLeft(node2);
        root.setRight(node3);
        node2.setLeft(node4);
        node2.setRight(node5);
        node3.setLeft(node6);
        node3.setRight(node7);

        System.out.println("--- Tree Structure ---");
        TreeVisualizer.printTree(root);
        System.out.println();

        // --- Test Case 1: Vertical Sum ---
        System.out.println("--- Test Case 1: Vertical Sum ---");
        Map<Integer, Double> verticalSums = verticalSumFinder.verticalSum(root);
        System.out.println("Vertical Sums: " + verticalSums);
        // Expected: {-2=4.0, -1=2.0, 0=12.0, 1=3.0, 2=7.0}
        System.out.println();
    }
}