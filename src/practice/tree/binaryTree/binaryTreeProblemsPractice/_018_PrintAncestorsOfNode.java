package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

/**
 * This class provides a method to print all ancestors of a given node in a binary practice.tree.
 */
public class _018_PrintAncestorsOfNode {

    private boolean printAncestors(BinaryTreeNode<Integer> root, int i) {
        return false;
    }


    public static void main(String[] args) {
        _018_PrintAncestorsOfNode ancestorPrinter = new _018_PrintAncestorsOfNode();

        /*
         * Construct the following binary practice.tree:
         *
         *         1
         *        / \
         *       2   3
         *      / \   \
         *     4   5   6
         *        /
         *       7
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));
        root.getRight().setRight(new BinaryTreeNode<>(6));
        root.getLeft().getRight().setLeft(new BinaryTreeNode<>(7));

        System.out.println("--- Tree Structure ---");
        TreeVisualizer.printTree(root);
        System.out.println();

        // --- Test Case 1: Find ancestors of node 7 ---
        System.out.println("--- Test Case 1: Ancestors of node 7 ---");
        System.out.print("Ancestors: ");
        ancestorPrinter.printAncestors(root, 7); // Expected: 5 2 1
        System.out.println("\n");

        // --- Test Case 2: Find ancestors of node 4 ---
        System.out.println("--- Test Case 2: Ancestors of node 4 ---");
        System.out.print("Ancestors: ");
        ancestorPrinter.printAncestors(root, 4); // Expected: 2 1
        System.out.println("\n");

        // --- Test Case 3: Find ancestors of root node 1 ---
        System.out.println("--- Test Case 3: Ancestors of root node 1 ---");
        System.out.print("Ancestors: ");
        ancestorPrinter.printAncestors(root, 1); // Expected: (No ancestors)
        System.out.println("\n");

        // --- Test Case 4: Node not in practice.tree ---
        System.out.println("--- Test Case 4: Node not in practice.tree (99) ---");
        ancestorPrinter.printAncestors(root, 99); // Expected: Node not found message
        System.out.println();
    }


}