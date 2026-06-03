package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

/**
 * This class provides a method to print all ancestors of a given node in a binary tree.
 */
public class _018_PrintAncestorsOfNode {

    /**
     * Public method to initiate printing the ancestors of a target node.
     *
     * @param root   The root of the binary practice.tree.
     * @param target The data value of the node whose ancestors are to be printed.
     * @param <T>    The type of data in the tree nodes.
     */
    public <T> void printAncestors(BinaryTreeNode<T> root, T target) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        if (!printAncestorsRecursive(root, target)) {
            System.out.println("Node with value '" + target + "' not found in the tree.");
        }
    }

    /**
     * A recursive helper function that traverses the tree to find the target node.
     * If the target is found in either the left or right subtree of the current node,
     * it prints the current node's data and returns true to its parent.
     *
     * @param node   The current node in the traversal.
     * @param target The data value being searched for.
     * @param <T>    The type of data in the tree nodes.
     * @return true if the target is found in the subtree of the current node, false otherwise.
     */
    private <T> boolean printAncestorsRecursive(BinaryTreeNode<T> node, T target) {
        // Base case: If the node is null, the target cannot be in this path.
        if (node == null) {
            return false;
        }

        // If the current node is the target, return true to signal its presence to the parent.
        if (node.getData().equals(target)) {
            //System.out.print(node.getData() + " ");
            return true;
        }

        // Check if the target is in the left or right subtree.
        boolean isTargetInLeftSubtree = printAncestorsRecursive(node.getLeft(), target);
        boolean isTargetInRightSubtree = printAncestorsRecursive(node.getRight(), target);

        // If the target was found in either the left or right subtree, then the current node
        // is an ancestor. Print its data and return true up the call stack.
        if (isTargetInLeftSubtree || isTargetInRightSubtree) {
            System.out.print(node.getData() + " ");
            return true;
        }

        // If the target was not found in either subtree, return false.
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