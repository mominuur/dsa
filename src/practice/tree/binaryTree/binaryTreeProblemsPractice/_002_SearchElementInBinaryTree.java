package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _002_SearchElementInBinaryTree {

    public boolean searchRecursive(BinaryTreeNode<Integer> root, int elementToBeSearched){
        if(root == null)
            return false;
        return (root.getData() == elementToBeSearched || searchRecursive(root.getLeft(), elementToBeSearched) || searchRecursive(root.getRight(), elementToBeSearched));
    }

    public boolean searchIterative(BinaryTreeNode<Integer> root, int data) {
        if (root == null) {
            return false;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            BinaryTreeNode<Integer> currentNode = queue.poll();

            if (currentNode.getData() == data) {
                return true; // Found the element
            }

            if (currentNode.getLeft() != null) {
                queue.offer(currentNode.getLeft());
            }

            if (currentNode.getRight() != null) {
                queue.offer(currentNode.getRight());
            }
        }

        // If the loop completes, the element was not found.
        return false;
    }

    public static void main(String[] args) {
        //        10
        //       /  \
        //      5    20
        //     / \   /
        //    2   8 15
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(10);
        root.setLeft(new BinaryTreeNode<>(5));
        root.setRight(new BinaryTreeNode<>(20));
        root.getLeft().setLeft(new BinaryTreeNode<>(2));
        root.getLeft().setRight(new BinaryTreeNode<>(8));
        root.getRight().setLeft(new BinaryTreeNode<>(15));

        _002_SearchElementInBinaryTree searcher = new _002_SearchElementInBinaryTree();

        System.out.println("--- Recursive Search ---");
        System.out.println("Searching for 15 (exists): " + searcher.searchRecursive(root, 15)); // Expected: true
        System.out.println("Searching for 99 (does not exist): " + searcher.searchRecursive(root, 99)); // Expected: false
        System.out.println("Searching in an empty practice.tree: " + searcher.searchRecursive(null, 10)); // Expected: false

        System.out.println("\n--- Iterative Search ---");
        System.out.println("Searching for 15 (exists): " + searcher.searchIterative(root, 15)); // Expected: true
        System.out.println("Searching for 99 (does not exist): " + searcher.searchIterative(root, 99)); // Expected: false
        System.out.println("Searching in an empty practice.tree: " + searcher.searchIterative(null, 10)); // Expected: false
    }
}