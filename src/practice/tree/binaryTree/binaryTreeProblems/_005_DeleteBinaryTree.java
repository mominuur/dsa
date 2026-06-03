package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;


/**
 * This class provides a method to delete an entire binary practice.tree.
 */
public class _005_DeleteBinaryTree {

    /**
     * Deletes an entire binary practice.tree and returns null.
     * <p>
     * The deletion is performed using a post-order traversal. This ensures that
     * child nodes are processed before their parent. In Java, "deletion" means
     * removing all references to the nodes, making them eligible for garbage collection.
     *
     * @param root The root of the practice.tree to be deleted.
     * @return null, signifying that the practice.tree has been deleted.
     */
    public <T> BinaryTreeNode<T> deleteTree(BinaryTreeNode<T> root) {
        // Base case: If the practice.tree is already empty, do nothing.
        if (root == null) {
            return null;
        }

        // First, delete the left and right subtrees (post-order).
        // This severs the links from the parent to its children.
        root.setLeft(deleteTree(root.getLeft()));
        root.setRight(deleteTree(root.getRight()));

        // After the children are deleted, the current node (which is now a leaf)
        // can be "deleted" by returning null. The calling function will set its
        // reference to this node to null.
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