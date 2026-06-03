package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

public class _010_DiameterOfBinaryTree {

    /**
     * Calculates the diameter of a binary tree using a recursive approach with O(n^2) time complexity.
     * The diameter is the longest path between any two nodes in the tree.
     * This path may or may not pass through the root.

     * For each node, it calculates:
     * 1. The diameter of the left subtree.
     * 2. The diameter of the right subtree.
     * 3. The path length that passes through the current node (height of left subtree + height of right subtree).
     * The diameter at the current node is the maximum of these three values.
     *
     * @param root The root of the binary practice.tree.
     * @return The diameter of the binary practice.tree.
     */
    public int diameterOfBinaryTree(BinaryTreeNode<Integer> root) {
        if(root == null){
            return 0;
        }
        int left_height = height(root.getLeft());
        int right_height = height(root.getRight());

        int left = diameterOfBinaryTree(root.getLeft());
        int right = diameterOfBinaryTree(root.getRight());

        return (Math.max(left_height + right_height,Math.max(left, right)));
    }

    /**
     * Helper function to calculate the height of a node.
     * The height of a node is the number of edges on the longest path from the node to a leaf.
     *
     * @param node The node for which to calculate the height.
     * @return The height of the node.
     */
    private int height(BinaryTreeNode<Integer> node) {
        if(node == null){
            return 0;
        }
        return 1 + Math.max(height(node.getRight()), height(node.getLeft()));
    }

    // O(n) approach
    int diameter = 0;

    /**
     * Calculates the diameter of a binary tree using an efficient O(n) approach.
     * This method uses a post-order traversal to calculate the height of each node
     * and update the diameter simultaneously, avoiding the repeated height calculations
     * of the O(n^2) approach.
     *
     * @param root The root of the binary practice.tree.
     * @return The diameter of the binary practice.tree.
     */
    public int diameterOfBinaryTreeEfficient(BinaryTreeNode<Integer> root) {
        diameter = 0;
        heightAndDiameter(root);
        return diameter;
    }

    /**
     * Helper function that calculates the height of a node and updates the diameter of the tree.
     * It performs a post-order traversal. For each node, it calculates the height of its
     * left and right subtrees, updates the global diameter if the path through the current
     * node is longer, and returns the height of the current node to its parent.
     *
     * @param root The current node in the traversal.
     * @return The height of the subtree rooted at the current node.
     */
    private int heightAndDiameter(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return 0;
        }


        // Recursively find the height of the left and right subtrees
        int leftHeight = heightAndDiameter(root.getLeft());
        int rightHeight = heightAndDiameter(root.getRight());

        // Update the diameter if the path through the current root is the longest found so far
        diameter = Math.max(diameter, leftHeight + rightHeight);

        // Return the height of the current node to the parent
        return 1 + Math.max(leftHeight, rightHeight);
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