package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _009_DeepestNodeOfBinaryTree {
    int maxDepth = -1;
    BinaryTreeNode<Integer> deepestNode;
    public BinaryTreeNode<Integer> deepestNodeInBinaryTreeRecursive(BinaryTreeNode<Integer> root){
        deepestNode = null;
        maxDepth = -1;
        deepestNodeInBinaryTreeRecursiveHelper(root, 0);
        return deepestNode;
    }

    private void deepestNodeInBinaryTreeRecursiveHelper(BinaryTreeNode<Integer> root, int depth) {
        if(root == null){
            return;
        }
        if(depth > maxDepth){
            maxDepth = depth;
            deepestNode = root;
        }
        deepestNodeInBinaryTreeRecursiveHelper(root.getLeft(), depth + 1);
        deepestNodeInBinaryTreeRecursiveHelper(root.getRight(), depth + 1);
    }

    /**
     * Finds the deepest node in a binary practice.tree using an iterative, level-order traversal.
     * If multiple nodes share the same maximum depth, this returns the last one found (the right-most one).
     *
     * @param root The root of the binary practice.tree.
     * @return The deepest BinaryTreeNode, or null if the practice.tree is empty.
     */
    public BinaryTreeNode<Integer> deepestNodeInBinaryTreeIterative(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return null;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        BinaryTreeNode<Integer> currentNode = null;

        while (!queue.isEmpty()) {
            currentNode = queue.poll();

            if (currentNode.getLeft() != null) {
                queue.offer(currentNode.getLeft());
            }
            if (currentNode.getRight() != null) {
                queue.offer(currentNode.getRight());
            }
        }
        return currentNode;
    }

    public static void main(String[] args) {
        _009_DeepestNodeOfBinaryTree finder = new _009_DeepestNodeOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Deepest Node: null");
        BinaryTreeNode<Integer> deepest1Rec = finder.deepestNodeInBinaryTreeRecursive(null);
        System.out.println("Actual (Recursive): " + (deepest1Rec != null ? deepest1Rec.getData() : "null"));
        BinaryTreeNode<Integer> deepest1Itr = finder.deepestNodeInBinaryTreeIterative(null);
        System.out.println("Actual (Iterative): " + (deepest1Itr != null ? deepest1Itr.getData() : "null"));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        System.out.println("Expected Deepest Node: 10");
        BinaryTreeNode<Integer> deepest2Rec = finder.deepestNodeInBinaryTreeRecursive(root2);
        System.out.println("Actual (Recursive): " + deepest2Rec.getData());
        BinaryTreeNode<Integer> deepest2Itr = finder.deepestNodeInBinaryTreeIterative(root2);
        System.out.println("Actual (Iterative): " + deepest2Itr.getData());
        System.out.println();

        // --- Test Case 3: Left-Skewed Tree ---
        /*
         *        1
         *       /
         *      2
         *     /
         *    3  (Deepest)
         */
        System.out.println("--- Test Case 3: Left-Skewed Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.getLeft().setLeft(new BinaryTreeNode<>(3));
        System.out.println("Expected Deepest Node: 3");
        BinaryTreeNode<Integer> deepest3Rec = finder.deepestNodeInBinaryTreeRecursive(root3);
        System.out.println("Actual (Recursive): " + deepest3Rec.getData());
        BinaryTreeNode<Integer> deepest3Itr = finder.deepestNodeInBinaryTreeIterative(root3);
        System.out.println("Actual (Iterative): " + deepest3Itr.getData());
        System.out.println();

        // --- Test Case 4: General Unbalanced Tree ---
        /*
         *        10
         *       /  \
         *      20   30
         *     /      \
         *    40       50
         *   /
         *  60 (Deepest)
         */
        System.out.println("--- Test Case 4: General Unbalanced Tree ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(10);
        root4.setLeft(new BinaryTreeNode<>(20));
        root4.setRight(new BinaryTreeNode<>(30));
        root4.getLeft().setLeft(new BinaryTreeNode<>(40));
        root4.getRight().setRight(new BinaryTreeNode<>(50));
        root4.getLeft().getLeft().setLeft(new BinaryTreeNode<>(60));
        System.out.println("Expected Deepest Node: 60");
        BinaryTreeNode<Integer> deepest4Rec = finder.deepestNodeInBinaryTreeRecursive(root4);
        System.out.println("Actual (Recursive): " + deepest4Rec.getData());
        BinaryTreeNode<Integer> deepest4Itr = finder.deepestNodeInBinaryTreeIterative(root4);
        System.out.println("Actual (Iterative): " + deepest4Itr.getData());
        System.out.println();
    }
}