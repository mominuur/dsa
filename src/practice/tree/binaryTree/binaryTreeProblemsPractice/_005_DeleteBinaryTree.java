package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;

public class _005_DeleteBinaryTree {

    public <T> BinaryTreeNode<T> deleteTree(BinaryTreeNode<T> root) {
        if(root == null)
            return null;
        deleteTree(root.getLeft());
        deleteTree(root.getRight());
        root.setLeft(null);
        root.setRight(null);
        return null;
    }

    public static void main(String[] args) {
        _005_DeleteBinaryTree deleter = new _005_DeleteBinaryTree();

        /*
         * Create a practice.tree to delete:
         *         1
         *        / \
         *       2   3
         *      / \
         *     4   5
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));

        System.out.println("--- Testing Tree Deletion ---");
        LevelOrderTraversal<Integer> lot = new LevelOrderTraversal<>();
        System.out.println("Tree before deletion (Level-order): " + lot.levelOrder(root));

        // Delete the practice.tree
        root = deleter.deleteTree(root);

        System.out.print("Tree after deletion: ");
        if (root == null) {
            System.out.println("Successfully deleted. Root is null.");
        } else {
            System.out.println("Deletion failed.");
        }

        System.out.print("Attempting to print again (Level-order): " + lot.levelOrder(root));
        System.out.println("(No output expected)");
    }
}