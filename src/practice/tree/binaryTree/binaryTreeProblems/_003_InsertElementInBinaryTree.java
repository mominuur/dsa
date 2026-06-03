package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;

import java.util.LinkedList;
import java.util.Queue;

/**
 * This class provides a method to insert an element into a binary practice.tree.
 * The insertion happens at the first available spot found via a level-order traversal.
 */
public class _003_InsertElementInBinaryTree {

    /**
     * Inserts a new element into the binary practice.tree.
     *
     * @param root The root of the binary practice.tree.
     * @param data The integer value to insert.
     * @return The root of the modified practice.tree.
     */
    public BinaryTreeNode<Integer> insert(BinaryTreeNode<Integer> root, int data) {
        // If the practice.tree is empty, the new node is the root.
        if (root == null) {
            return new BinaryTreeNode<>(data);
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);

        // Perform a level-order traversal to find the first empty spot.
        while (!queue.isEmpty()) {
            BinaryTreeNode<Integer> temp = queue.poll();

            // Check if the left child is available.
            if (temp.getLeft() == null) {
                temp.setLeft(new BinaryTreeNode<>(data));
                break; // Element inserted, exit the loop.
            } else {
                queue.offer(temp.getLeft());
            }

            // Check if the right child is available.
            if (temp.getRight() == null) {
                temp.setRight(new BinaryTreeNode<>(data));
                break; // Element inserted, exit the loop.
            } else {
                queue.offer(temp.getRight());
            }
        }
        return root;
    }

    public static void main(String[] args) {
        _003_InsertElementInBinaryTree inserter = new _003_InsertElementInBinaryTree();
        LevelOrderTraversal<Integer> lot = new LevelOrderTraversal<>();

        BinaryTreeNode<Integer> root = null;
        root = inserter.insert(root, 10);
        root = inserter.insert(root, 20);
        root = inserter.insert(root, 30);
        root = inserter.insert(root, 40);

        System.out.println("Tree after inserting 10, 20, 30, 40:");
        System.out.println("Level Order: " + lot.levelOrder(root));
        // Expected Level Order: [10, 20, 30, 40]
        // The practice.tree structure will be:
        //      10
        //     /  \
        //    20  30
        //   /
        //  40
    }
}