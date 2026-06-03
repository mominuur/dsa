package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

public class _009_DeepestNodeOfBinaryTree {

    public BinaryTreeNode deepestNodeInBinaryTreeRecursive(BinaryTreeNode root){
        //TODO: Write your logic here
        return null;
    }

    public BinaryTreeNode deepestNodeInBinaryTreeIterative(BinaryTreeNode root) {
        //TODO: Write your logic here
        return null;
    }

    public static void main(String[] args) {
        _009_DeepestNodeOfBinaryTree finder = new _009_DeepestNodeOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Deepest Node: null");
        BinaryTreeNode deepest1Rec = finder.deepestNodeInBinaryTreeRecursive(null);
        System.out.println("Actual (Recursive): " + (deepest1Rec != null ? deepest1Rec.getData() : "null"));
        BinaryTreeNode deepest1Itr = finder.deepestNodeInBinaryTreeIterative(null);
        System.out.println("Actual (Iterative): " + (deepest1Itr != null ? deepest1Itr.getData() : "null"));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode root2 = new BinaryTreeNode(10);
        System.out.println("Expected Deepest Node: 10");
        BinaryTreeNode deepest2Rec = finder.deepestNodeInBinaryTreeRecursive(root2);
        System.out.println("Actual (Recursive): " + deepest2Rec.getData());
        BinaryTreeNode deepest2Itr = finder.deepestNodeInBinaryTreeIterative(root2);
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
        BinaryTreeNode root3 = new BinaryTreeNode(1);
        root3.setLeft(new BinaryTreeNode(2));
        root3.getLeft().setLeft(new BinaryTreeNode(3));
        System.out.println("Expected Deepest Node: 3");
        BinaryTreeNode deepest3Rec = finder.deepestNodeInBinaryTreeRecursive(root3);
        System.out.println("Actual (Recursive): " + deepest3Rec.getData());
        BinaryTreeNode deepest3Itr = finder.deepestNodeInBinaryTreeIterative(root3);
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
        BinaryTreeNode root4 = new BinaryTreeNode(10);
        root4.setLeft(new BinaryTreeNode(20));
        root4.setRight(new BinaryTreeNode(30));
        root4.getLeft().setLeft(new BinaryTreeNode(40));
        root4.getRight().setRight(new BinaryTreeNode(50));
        root4.getLeft().getLeft().setLeft(new BinaryTreeNode(60));
        System.out.println("Expected Deepest Node: 60");
        BinaryTreeNode deepest4Rec = finder.deepestNodeInBinaryTreeRecursive(root4);
        System.out.println("Actual (Recursive): " + deepest4Rec.getData());
        BinaryTreeNode deepest4Itr = finder.deepestNodeInBinaryTreeIterative(root4);
        System.out.println("Actual (Iterative): " + deepest4Itr.getData());
        System.out.println();
    }
}
