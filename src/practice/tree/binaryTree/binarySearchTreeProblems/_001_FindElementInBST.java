package practice.tree.binaryTree.binarySearchTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

public class _001_FindElementInBST {

    /**
     * Finds an element in a Binary Search Tree (BST) using recursion.
     *
     * @param root The root of the BST.
     * @param data The data to find.
     * @return The node containing the data, or null if not found.
     */
    public BinaryTreeNode<Integer> findInBst(BinaryTreeNode<Integer> root, int data) {
        // Base case: if the root is null, the element is not in the practice.tree.
        if (root == null) {
            return null;
        }

        // If the data is smaller than the root's data, search in the left subtree.
        if (data < root.getData()) {
            return findInBst(root.getLeft(), data);
        // If the data is larger than the root's data, search in the right subtree.
        } else if (data > root.getData()) {
            return findInBst(root.getRight(), data);
        }

        // If the data is equal to the root's data, we found the node.
        return root;
    }

    /**
     * Finds an element in a Binary Search Tree (BST) using iteration.
     *
     * @param root The root of the BST.
     * @param data The data to find.
     * @return The node containing the data, or null if not found.
     */
    public BinaryTreeNode<Integer> findInBstNonRecursive(BinaryTreeNode<Integer> root, int data) {
        if (root == null) {
            return null;
        }
        BinaryTreeNode<Integer> currentNode = root;
        while (currentNode != null) {
            if (data < currentNode.getData()) {
                currentNode = currentNode.getLeft();
            } else if (data > currentNode.getData()) {
                currentNode = currentNode.getRight();
            } else {
                return currentNode;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // Create a sample BST
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(4);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(6));
        root.getLeft().setLeft(new BinaryTreeNode<>(1));
        root.getLeft().setRight(new BinaryTreeNode<>(3));
        root.getRight().setLeft(new BinaryTreeNode<>(5));
        root.getRight().setRight(new BinaryTreeNode<>(7));

        _001_FindElementInBST finder = new _001_FindElementInBST();

        System.out.println("--- Recursive Method ---");
        // Test case 1: Find an element that exists
        int dataToFind = 5;
        BinaryTreeNode<Integer> foundNode = finder.findInBst(root, dataToFind);
        if (foundNode != null) {
            System.out.println("Found element: " + foundNode.getData());
        } else {
            System.out.println("Element " + dataToFind + " not found.");
        }

        // Test case 2: Find an element that does not exist
        int dataToFind2 = 8;
        BinaryTreeNode<Integer> notFoundNode = finder.findInBst(root, dataToFind2);
        if (notFoundNode != null) {
            System.out.println("Found element: " + notFoundNode.getData());
        } else {
            System.out.println("Element " + dataToFind2 + " not found.");
        }

        System.out.println("\n--- Non-Recursive Method ---");
        // Test case 3: Find an element that exists
        BinaryTreeNode<Integer> foundNodeNonRecursive = finder.findInBstNonRecursive(root, dataToFind);
        if (foundNodeNonRecursive != null) {
            System.out.println("Found element: " + foundNodeNonRecursive.getData());
        } else {
            System.out.println("Element " + dataToFind + " not found.");
        }

        // Test case 4: Find an element that does not exist
        BinaryTreeNode<Integer> notFoundNodeNonRecursive = finder.findInBstNonRecursive(root, dataToFind2);
        if (notFoundNodeNonRecursive != null) {
            System.out.println("Found element: " + notFoundNodeNonRecursive.getData());
        } else {
            System.out.println("Element " + dataToFind2 + " not found.");
        }
    }
}
