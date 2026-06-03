package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;

public class _014_MirrorOfBinaryTree {

    private static <T> BinaryTreeNode<T> mirror(BinaryTreeNode<T> root) {
        if(root == null)
            return null;
        BinaryTreeNode<T> left = root.getLeft();
        root.setLeft(root.getRight());
        root.setRight(left);

        mirror(root.getLeft());
        mirror(root.getRight());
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
        System.out.println(lot.levelOrder(root));
        System.out.println();

        // Convert the practice.tree to its mirror image.
        BinaryTreeNode<Integer> mirroredRoot = mirror(root);

        // Print the mirrored practice.tree using level-order traversal.
        System.out.println("Mirrored practice.tree:");
        System.out.println(lot.levelOrder(mirroredRoot));
    }
}