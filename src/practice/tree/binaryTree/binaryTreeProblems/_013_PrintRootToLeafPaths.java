package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import java.util.ArrayList;
import java.util.List;

public class _013_PrintRootToLeafPaths {

    /**
     * Public entry point to initiate the printing of all root-to-leaf paths.
     *
     * @param root The root of the binary practice.tree.
     */
    public void printAllRootToLeafPaths(BinaryTreeNode<Integer> root) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        // Use a List to store the current path
        List<Integer> currentPath = new ArrayList<>();
        printPathsRecursive(root, currentPath);
    }

    /**
     * A recursive helper function to find and print all root-to-leaf paths.
     * It uses a depth-first search approach and backtracking.
     *
     * @param node        The current node being visited in the traversal.
     * @param currentPath A list representing the path from the root to the current node's parent.
     */
    private void printPathsRecursive(BinaryTreeNode<Integer> node, List<Integer> currentPath) {
       if(node == null){
           return;
       }
       currentPath.add(node.getData());
       if(node.getLeft() == null && node.getRight() == null){
           printPath(currentPath);
       }
       printPathsRecursive(node.getLeft(), new ArrayList<>(currentPath));
       printPathsRecursive(node.getRight(), new ArrayList<>(currentPath));
    }

    /**
     * Public entry point for an efficient method to print all root-to-leaf paths.
     * This version uses backtracking to achieve better time and space complexity.
     *
     * @param root The root of the binary practice.tree.
     */
    public void printAllRootToLeafPathsEfficient(BinaryTreeNode<Integer> root) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        // Use a single List to store the current path and backtrack.
        List<Integer> currentPath = new ArrayList<>();
        printPathsRecursiveEfficient(root, currentPath);
    }

    /**
     * An efficient recursive helper that finds and prints all root-to-leaf paths
     * using backtracking.
     *
     * @param node        The current node being visited.
     * @param currentPath The list representing the path from the root to the current node.
     */
    private void printPathsRecursiveEfficient(BinaryTreeNode<Integer> node, List<Integer> currentPath) {
        if (node == null) {
            return;
        }

        currentPath.add(node.getData());

        if (node.getLeft() == null && node.getRight() == null) {
            printPath(currentPath);
        } else {
            printPathsRecursiveEfficient(node.getLeft(), currentPath);
            printPathsRecursiveEfficient(node.getRight(), currentPath);
        }
        currentPath.remove(currentPath.size() - 1); // Backtrack
    }

    /**
     * Helper function to format and print a given path.
     *
     * @param path The list of integers representing a root-to-leaf path.
     */
    private void printPath(List<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + (i == path.size() - 1 ? "" : " -> "));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        _013_PrintRootToLeafPaths pathPrinter = new _013_PrintRootToLeafPaths();

        // --- Test Case 1: General Tree ---
        /*
         *        1
         *       / \
         *      2   3
         *     / \   \
         *    4   5   6
         * Paths:
         * 1 -> 2 -> 4
         * 1 -> 2 -> 5
         * 1 -> 3 -> 6
         */
        System.out.println("--- Test Case 1: General Tree ---");
        BinaryTreeNode<Integer> root1 = new BinaryTreeNode<>(1);
        root1.setLeft(new BinaryTreeNode<>(2));
        root1.setRight(new BinaryTreeNode<>(3));
        root1.getLeft().setLeft(new BinaryTreeNode<>(4));
        root1.getLeft().setRight(new BinaryTreeNode<>(5));
        root1.getRight().setRight(new BinaryTreeNode<>(6));
        System.out.println("Inefficient version:");
        pathPrinter.printAllRootToLeafPaths(root1); // O(N*H)
        System.out.println("\nEfficient version (backtracking):");
        pathPrinter.printAllRootToLeafPathsEfficient(root1); // O(N)
        System.out.println();

        // --- Test Case 2: Skewed Tree ---
        /*
         *        10
         *       /
         *      8
         *       \
         *        3
         * Path: 10 -> 8 -> 3
         */
        System.out.println("--- Test Case 2: Skewed Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        root2.setLeft(new BinaryTreeNode<>(8));
        root2.getLeft().setRight(new BinaryTreeNode<>(3));
        System.out.println("Inefficient version:");
        pathPrinter.printAllRootToLeafPaths(root2);
        System.out.println("\nEfficient version (backtracking):");
        pathPrinter.printAllRootToLeafPathsEfficient(root2);
        System.out.println();

        // --- Test Case 3: Single Node Tree ---
        System.out.println("--- Test Case 3: Single Node Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(42);
        System.out.println("Inefficient version:");
        pathPrinter.printAllRootToLeafPaths(root3);
        System.out.println("\nEfficient version (backtracking):");
        pathPrinter.printAllRootToLeafPathsEfficient(root3);
        System.out.println();

        // --- Test Case 4: Null Tree ---
        System.out.println("--- Test Case 4: Null Tree ---");
        pathPrinter.printAllRootToLeafPathsEfficient(null);
        System.out.println();
    }
}