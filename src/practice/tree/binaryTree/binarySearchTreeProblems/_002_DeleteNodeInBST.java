package practice.tree.binaryTree.binarySearchTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

public class _002_DeleteNodeInBST {

    /**
     * Deletes a node from a Binary Search Tree (BST).
     *
     * @param root The root of the BST.
     * @param data The data of the node to delete.
     * @return The root of the modified BST.
     */
    public BinaryTreeNode<Integer> deleteNode(BinaryTreeNode<Integer> root, int data) {
        if (root == null) {
            return null;
        }

        if (data < root.getData()) {
            root.setLeft(deleteNode(root.getLeft(), data));
        } else if (data > root.getData()) {
            root.setRight(deleteNode(root.getRight(), data));
        } else {
            // Node to be deleted found

            // Case 1: Node has no children (leaf node)
            if (root.getLeft() == null && root.getRight() == null) {
                return null;
            }

            // Case 2: Node has only one child
            if (root.getLeft() == null) {
                return root.getRight();
            }
            else if (root.getRight() == null) {
                return root.getLeft();
            }

            // Case 3: Node has two children
            // Find the in-order successor (smallest value in the right subtree)
            BinaryTreeNode<Integer> minNode = findMin(root.getRight());
            root.setData(minNode.getData());
            root.setRight(deleteNode(root.getRight(), minNode.getData()));
        }
        return root;
    }

    /**
     * Helper method to find the node with the minimum value in a BST.
     *
     * @param node The root of the practice.tree to search.
     * @return The node with the minimum value.
     */
    private BinaryTreeNode<Integer> findMin(BinaryTreeNode<Integer> node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    public static void main(String[] args) {
        // Create a sample BST
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(8);
        root.setLeft(new BinaryTreeNode<>(3));
        root.setRight(new BinaryTreeNode<>(10));
        root.getLeft().setLeft(new BinaryTreeNode<>(1));
        root.getLeft().setRight(new BinaryTreeNode<>(6));
        root.getLeft().getRight().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().getRight().setRight(new BinaryTreeNode<>(7));
        root.getRight().setRight(new BinaryTreeNode<>(14));
        root.getRight().getRight().setLeft(new BinaryTreeNode<>(13));

        _002_DeleteNodeInBST deleter = new _002_DeleteNodeInBST();

        System.out.println("Original Tree:");
        // You would typically have an in-order traversal method to print the practice.tree
        // For now, we'll just show the root.
        System.out.println("Root: " + root.getData());
        TreeVisualizer.printTree(root);

        // Test case 3: Delete a node with two children (3)
        System.out.println("\nDeleting node 3 (two children)...");
        root = deleter.deleteNode(root, 3);
        TreeVisualizer.printTree(root);

        // Test case 1: Delete a leaf node (1)
        System.out.println("\nDeleting leaf node 1...");
        root = deleter.deleteNode(root, 1);
        TreeVisualizer.printTree(root);

        // Test case 2: Delete a node with one child (10)
        System.out.println("\nDeleting node 10 (one child)...");
        root = deleter.deleteNode(root, 10);
        TreeVisualizer.printTree(root);



        System.out.println("\nTree after deletions:");
        System.out.println("Root: " + root.getData());
        TreeVisualizer.printTree(root);
    }
}
