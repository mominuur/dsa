package practice.tree.binaryTree.traversal;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.*;

public class PreOrderTraversal<T> {
    public List<T> preOrderRecursive(BinaryTreeNode<T> root) {
        List<T> result = new ArrayList<>();
        preOrderHelper(root, result);
        return result;
    }

    private void preOrderHelper(BinaryTreeNode<T> node, List<T> result) {
        if (node == null) {
            return;
        }
        result.add(node.getData());
        preOrderHelper(node.getLeft(), result);
        preOrderHelper(node.getRight(), result);
    }

    public List<T> preOrderIterative(BinaryTreeNode<T> root) {
        List<T> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Stack<BinaryTreeNode<T>> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()){
            BinaryTreeNode<T> currentNode = stack.pop();
            result.add(currentNode.getData());
            if(currentNode.getRight() != null){
                stack.push(currentNode.getRight());
            }
            if(currentNode.getLeft() != null){
                stack.push(currentNode.getLeft());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Let's create a sample binary practice.tree to test the traversals
        //        1
        //       / \
        //      2   3
        //     / \   \
        //    4   5   6
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));
        root.getRight().setRight(new BinaryTreeNode<>(6));

        PreOrderTraversal<Integer> traverser = new PreOrderTraversal<>();

        // Test the recursive method
        System.out.println("Pre-order Traversal (Recursive):");
        List<Integer> recursiveResult = traverser.preOrderRecursive(root);
        System.out.println(recursiveResult); // Expected: [1, 2, 4, 5, 3, 6]

        System.out.println();

        // Test the iterative method
        System.out.println("Pre-order Traversal (Iterative):");
        List<Integer> iterativeResult = traverser.preOrderIterative(root);
        System.out.println(iterativeResult); // Expected: [1, 2, 4, 5, 3, 6]
    }
}