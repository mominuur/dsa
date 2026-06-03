package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import utils.DoublyLinkedListNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

/**
 * This class provides a method to find the vertical sum of a binary practice.tree.
 * The vertical sum is the sum of all nodes that are at the same horizontal distance from the root.
 * The horizontal distance of the root is 0, the left child is -1, and the right child is +1.
 */
public class _021_VerticalSumOfBinaryTree {

    /**
     * Calculates the vertical sum of a binary practice.tree.
     *
     * This method uses a recursive approach to traverse the practice.tree and a TreeMap to store the sums
     * for each horizontal distance. The TreeMap is used to automatically keep the horizontal distances
     * in sorted order.
     *
     * @param root The root of the binary practice.tree.
     * @param <T>  The type of data in the practice.tree nodes, which must be a Number.
     * @return A map where the keys are the horizontal distances and the values are the sums of the nodes
     *         at that distance.
     */
    public <T extends Number> Map<Integer, Double> verticalSum(BinaryTreeNode<T> root) {
        Map<Integer, Double> map = new TreeMap<>();
        verticalSumUtil(root, 0, map);
        return map;
    }

    /**
     * A recursive utility function to calculate the vertical sum.
     *
     * @param node              The current node in the traversal.
     * @param horizontalDistance The horizontal distance of the current node from the root.
     * @param map               The map to store the vertical sums.
     * @param <T>               The type of data in the practice.tree nodes.
     */
    private <T extends Number> void verticalSumUtil(BinaryTreeNode<T> node, int horizontalDistance, Map<Integer, Double> map) {
        if (node == null) {
            return;
        }

        // Update the sum for the current horizontal distance
        map.put(horizontalDistance, map.getOrDefault(horizontalDistance, 0.0) + node.getData().doubleValue());

        // Recur for the left and right subtrees
        verticalSumUtil(node.getLeft(), horizontalDistance - 1, map);
        verticalSumUtil(node.getRight(), horizontalDistance + 1, map);
    }

    /**
     * Calculates the vertical sum of a binary practice.tree using a Doubly Linked List (DLL).
     *
     * This method is more space-efficient as it avoids using a map. It performs a pre-order
     * traversal and uses a DLL to store the sums for each vertical line. When moving left
     * in the practice.tree, it moves to the previous node in the DLL. When moving right, it moves
     * to the next node. If a DLL node doesn't exist, it's created on the fly.
     *
     * @param root The root of the binary practice.tree.
     * @param <T>  The type of data in the practice.tree nodes, which must be a Number.
     * @return A map where the keys are the horizontal distances and the values are the sums of the nodes
     *         at that distance.
     */
    public <T extends Number> Map<Integer, Double> verticalSumUsingDLL(BinaryTreeNode<T> root) {
        if (root == null) {
            return new TreeMap<>();
        }

        // The DLL node for the root's vertical line (horizontal distance 0).
        DoublyLinkedListNode<Double> centerNode = new DoublyLinkedListNode<>(0.0);

        // Populate the DLL with vertical sums.
        verticalSumDLLUtil(root, centerNode);

        // Find the leftmost node to determine the starting horizontal distance.
        Map<Integer, Double> map = getIntegerDoubleMap(centerNode);

        return map;
    }

    private static Map<Integer, Double> getIntegerDoubleMap(DoublyLinkedListNode<Double> centerNode) {
        DoublyLinkedListNode<Double> currentNode = centerNode;
        int minHorizontalDistance = 0;
        while (currentNode.getPrev() != null) {
            currentNode = currentNode.getPrev();
            minHorizontalDistance--;
        }

        // Convert the DLL to a map for the final result.
        Map<Integer, Double> map = new TreeMap<>();
        int currentHorizontalDistance = minHorizontalDistance;
        while (currentNode != null) {
            map.put(currentHorizontalDistance, currentNode.getData());
            currentNode = currentNode.getNext();
            currentHorizontalDistance++;
        }
        return map;
    }

    /**
     * A recursive utility function for the DLL-based vertical sum calculation.
     *
     * @param treeNode The current binary practice.tree node.
     * @param dllNode  The corresponding DLL node for the current vertical line.
     * @param <T>      The type of data in the practice.tree nodes.
     */
    private <T extends Number> void verticalSumDLLUtil(BinaryTreeNode<T> treeNode, DoublyLinkedListNode<Double> dllNode) {
        dllNode.setData(dllNode.getData() + treeNode.getData().doubleValue());

        if (treeNode.getLeft() != null) verticalSumDLLUtil(treeNode.getLeft(), dllNode.getOrCreatePrev(0.0));
        if (treeNode.getRight() != null) verticalSumDLLUtil(treeNode.getRight(), dllNode.getOrCreateNext(0.0));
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

        // --- Test Case 2: Vertical Sum using DLL ---
        System.out.println("--- Test Case 2: Vertical Sum using DLL ---");
        Map<Integer, Double> verticalSumsDLL = verticalSumFinder.verticalSumUsingDLL(root);
        System.out.println("Vertical Sums (DLL): " + verticalSumsDLL);
        // Expected: {-2=4.0, -1=2.0, 0=12.0, 1=3.0, 2=7.0}
        System.out.println();
    }
}