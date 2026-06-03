package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

public class _010_DiameterOfBinaryTree {

    public int diameterOfBinaryTree(BinaryTreeNode<Integer> root) {
        if(root == null){
            return 0;
        }
        int left = height(root.getLeft());
        int right = height(root.getRight());

        int currentD = left + right;

        int leftD = diameterOfBinaryTree(root.getLeft());
        int rightD = diameterOfBinaryTree(root.getRight());

        return Math.max(currentD, Math.max(leftD, rightD));
    }

    private int height(BinaryTreeNode<Integer> root) {
        if(root == null)
            return 0;
        return (1 + Math.max(height(root.getLeft()),height(root.getRight())));
    }

    public int diameterOfBinaryTreeEfficient(BinaryTreeNode<Integer> root) {
        int [] diameter = {0};
        findDiameter(root, diameter);
        return diameter[0];
    }

    private int findDiameter(BinaryTreeNode<Integer> root, int[] diameter) {
        if(root == null){
            return 0;
        }
        int left = findDiameter(root.getLeft(), diameter);
        int right = findDiameter(root.getRight(), diameter);

        if(diameter[0] < left + right){
            diameter[0] = left + right;
        }
        return 1 + Math.max(left,right);
    }

    public static void main(String[] args) {
        _010_DiameterOfBinaryTree diameterFinder = new _010_DiameterOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Diameter: 0");
        System.out.println("Actual (O(n^2)): " + diameterFinder.diameterOfBinaryTree(null));
        System.out.println("Actual (O(n)): " + diameterFinder.diameterOfBinaryTreeEfficient(null));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        System.out.println("Expected Diameter: 0");
        System.out.println("Actual (O(n^2)): " + diameterFinder.diameterOfBinaryTree(root2));
        System.out.println("Actual (O(n)): " + diameterFinder.diameterOfBinaryTreeEfficient(root2));
        System.out.println();

        // --- Test Case 3: Left-Skewed Tree ---
        /*
         *        1
         *       /
         *      2
         *     /
         *    3
         *   /
         *  4
         * Diameter is 3 (path: 4-3-2-1)
         */
        System.out.println("--- Test Case 3: Left-Skewed Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.getLeft().setLeft(new BinaryTreeNode<>(3));
        root3.getLeft().getLeft().setLeft(new BinaryTreeNode<>(4));
        System.out.println("Expected Diameter: 3");
        System.out.println("Actual (O(n^2)): " + diameterFinder.diameterOfBinaryTree(root3));
        System.out.println("Actual (O(n)): " + diameterFinder.diameterOfBinaryTreeEfficient(root3));
        System.out.println();

        // --- Test Case 4: General Unbalanced Tree ---
        /*
         *            1
         *           / \
         *          2   3
         *         / \
         *        4   5
         *           / \
         *          6   7
         *         /     \
         *        8       9
         * Diameter is 6 (path: 8-6-5-2-1-3 or 9-7-5-2-1-3)
         */
        System.out.println("--- Test Case 4: General Unbalanced Tree ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(1);
        root4.setLeft(new BinaryTreeNode<>(2));
        root4.setRight(new BinaryTreeNode<>(3));
        root4.getLeft().setLeft(new BinaryTreeNode<>(4));
        root4.getLeft().setRight(new BinaryTreeNode<>(5));
        root4.getLeft().getRight().setLeft(new BinaryTreeNode<>(6));
        root4.getLeft().getRight().setRight(new BinaryTreeNode<>(7));
        root4.getLeft().getRight().getLeft().setLeft(new BinaryTreeNode<>(8));
        root4.getLeft().getRight().getRight().setRight(new BinaryTreeNode<>(9));
        System.out.println("Expected Diameter: 6");
        System.out.println("Actual (O(n^2)): " + diameterFinder.diameterOfBinaryTree(root4));
        System.out.println("Actual (O(n)): " + diameterFinder.diameterOfBinaryTreeEfficient(root4));
        System.out.println();
    }
}