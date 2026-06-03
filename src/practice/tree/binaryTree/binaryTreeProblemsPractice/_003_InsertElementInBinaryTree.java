package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;

import java.util.LinkedList;
import java.util.Queue;

public class _003_InsertElementInBinaryTree {

    public BinaryTreeNode<Integer> insert(BinaryTreeNode<Integer> root, int data) {
        if (root == null) {
            return new BinaryTreeNode<>(data);
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            BinaryTreeNode<Integer> temp = queue.poll();

            if (temp.getLeft() == null) {
                temp.setLeft(new BinaryTreeNode<>(data));
                return root;
            } else {
                queue.offer(temp.getLeft());
            }

            if (temp.getRight() == null) {
                temp.setRight(new BinaryTreeNode<>(data));
                return root;
            } else {
                queue.offer(temp.getRight());
            }
        }
        return root;
    }

    public BinaryTreeNode<Integer> insertRecursive(BinaryTreeNode<Integer> root, int data){
        if (root == null) {
            return new BinaryTreeNode<>(data);
        }
        if (root.getLeft() == null) {
            root.setLeft(new BinaryTreeNode<>(data));
            return root;
        }
        if (root.getRight() == null) {
            root.setRight(new BinaryTreeNode<>(data));
            return root;
        }
        insertRecursive(root.getLeft(), data);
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

        // --- Test Recursive Insertion ---
        BinaryTreeNode<Integer> recursiveRoot = null;
        recursiveRoot = inserter.insertRecursive(recursiveRoot, 100);
        recursiveRoot = inserter.insertRecursive(recursiveRoot, 200);
        recursiveRoot = inserter.insertRecursive(recursiveRoot, 300);
        recursiveRoot = inserter.insertRecursive(recursiveRoot, 400);

        System.out.println("\nTree after recursive insertion of 100, 200, 300, 400:");
        System.out.println("Level Order: " + lot.levelOrder(recursiveRoot));
        // Expected Level Order: [100, 200, 300, 400]
    }
}