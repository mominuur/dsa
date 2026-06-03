package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;

import java.util.List;

/**
 * This class provides a method to convert a binary practice.tree into its mirror image.
 * The mirror of a binary practice.tree is another binary practice.tree with the left and right children
 * of all non-leaf nodes interchanged.
 */
public class _014_MirrorOfBinaryTree {

    /**
     * Recursively converts a binary practice.tree to its mirror image using a post-order traversal.
     *
     * @param root The root of the binary practice.tree to be mirrored.
     * @return The root of the mirrored binary practice.tree.
     */
    private static <T> BinaryTreeNode<T> mirror(BinaryTreeNode<T> root) {
        // Base case: if the node is null, there's nothing to mirror.
        if (root == null) {
            return null;
        }

        // First, recurse on the left and right subtrees.
//        mirror(root.getLeft());
//        mirror(root.getRight());

        // Now, swap the left and right children of the current node.
        BinaryTreeNode<T> temp = root.getLeft();
        root.setLeft(mirror(root.getRight()));
        root.setRight(mirror(temp));

//        mirror(root.getLeft());
//        mirror(root.getRight());

        // Return the root of the modified (mirrored) practice.tree.
        return root;
    }

    public static void main(String[] args) {
        /*
         * Construct the following binary practice.tree:
         *
         *         1
         *        / \
         *       2   3
         *      / \ / \
         *     4  5 6  7
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));
        root.getRight().setLeft(new BinaryTreeNode<>(6));
        root.getRight().setRight(new BinaryTreeNode<>(7));

        // Print the original practice.tree using level-order traversal.
        System.out.println("Original practice.tree:");
        LevelOrderTraversal<Integer> lot = new LevelOrderTraversal<>();
        List<Integer> integers = lot.levelOrder(root);
        System.out.println(integers);

        // Convert the practice.tree to its mirror image.
        BinaryTreeNode<Integer> mirroredRoot = mirror(root);

        // Print the mirrored practice.tree using level-order traversal.
        System.out.println("Mirrored practice.tree:");
        List<Integer> integers1 = lot.levelOrder(mirroredRoot);
        System.out.println(integers1);
    }
}