package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import java.util.ArrayList;
import java.util.List;

public class _013_PrintRootToLeafPaths {

    public void printAllRootToLeafPaths(BinaryTreeNode<Integer> root) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        // Use a List to store the current path
        List<Integer> currentPath = new ArrayList<>();
        printPathsRecursive(root, currentPath);
    }

    private void printPathsRecursive(BinaryTreeNode<Integer> root, List<Integer> currentPath) {
        if(root == null){
            return;
        }
        currentPath.add(root.getData());
        if(root.getLeft() == null && root.getRight() == null){
            printPath(currentPath);
        }
        printPathsRecursive(root.getLeft(), new ArrayList<>(currentPath));
        printPathsRecursive(root.getRight(), new ArrayList<>(currentPath));
    }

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
        pathPrinter.printAllRootToLeafPaths(root1);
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
        pathPrinter.printAllRootToLeafPaths(root2);
        System.out.println();

        // --- Test Case 3: Single Node Tree ---
        System.out.println("--- Test Case 3: Single Node Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(42);
        pathPrinter.printAllRootToLeafPaths(root3);
        System.out.println();

        // --- Test Case 4: Null Tree ---
        System.out.println("--- Test Case 4: Null Tree ---");
        pathPrinter.printAllRootToLeafPaths(null);
        System.out.println();
    }
}