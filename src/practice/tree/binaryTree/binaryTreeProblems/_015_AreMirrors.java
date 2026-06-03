package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

/**
 * This class provides a method to check if two binary trees are mirror images of each other.
 */
public class _015_AreMirrors {

    /**
     * Recursively checks if two binary trees are mirror images of each other.
     *
     * The core idea is to traverse both trees simultaneously. At each step, we compare the
     * current nodes. For the trees to be mirrors, not only must the current nodes' data be
     * the same, but the left subtree of the first practice.tree must be a mirror image of the
     * right subtree of the second practice.tree, and vice versa.
     *
     * @param root1 The root of the first binary practice.tree.
     * @param root2 The root of the second binary practice.tree.
     * @return True if the trees are mirrors, false otherwise.
     */
    public <T> boolean areMirrors(BinaryTreeNode<T> root1, BinaryTreeNode<T> root2) {
        // 1. Base Case: If both nodes are null, they are considered mirrors at this position.
        // This is the successful termination point for a branch of the recursion.
        if (root1 == null && root2 == null) {
            return true;
        }

        // 2. Failure Case: If one node is null but the other isn't, their structures differ,
        // so they cannot be mirrors.
        if (root1 == null || root2 == null) {
            return false;
        }

        // 3. Value Check: If the data at the current nodes is different, they are not mirrors.
        if (!root1.getData().equals(root2.getData())) {
            return false;
        }

        // 4. Recursive Step: This is the crucial part for the mirror check.
        // We need to ensure two conditions are met simultaneously:
        //    a) The left subtree of tree 1 is a mirror of the right subtree of tree 2.
        //    b) The right subtree of tree 1 is a mirror of the left subtree of tree 2.
        // The '&&' ensures that both of these symmetric conditions must be true for the
        // entire structure to be considered a mirror.
        return areMirrors(root1.getLeft(), root2.getRight()) && areMirrors(root1.getRight(), root2.getLeft());
    }

    public static void main(String[] args) {
        _015_AreMirrors checker = new _015_AreMirrors();

        // --- Test Case 1: Trees are mirrors ---
        /*
         * Tree 1:
         *        1
         *       / \
         *      2   3
         *     / \
         *    4   5
         *
         * Tree 2 (Mirror of Tree 1):
         *        1
         *       / \
         *      3   2
         *         / \
         *        5   4
         */
        System.out.println("--- Test Case 1: Trees are mirrors ---");
        BinaryTreeNode<Integer> rootA = new BinaryTreeNode<>(1);
        rootA.setLeft(new BinaryTreeNode<>(2));
        rootA.setRight(new BinaryTreeNode<>(3));
        rootA.getLeft().setLeft(new BinaryTreeNode<>(4));
        rootA.getLeft().setRight(new BinaryTreeNode<>(5));

        BinaryTreeNode<Integer> rootB = new BinaryTreeNode<>(1);
        rootB.setLeft(new BinaryTreeNode<>(3));
        rootB.setRight(new BinaryTreeNode<>(2));
        rootB.getRight().setLeft(new BinaryTreeNode<>(5));
        rootB.getRight().setRight(new BinaryTreeNode<>(4));

        System.out.println("Are trees mirrors? " + checker.areMirrors(rootA, rootB)); // Expected: true
        System.out.println();

        // --- Test Case 2: Trees are not mirrors ---
        /*
         * Tree 1 is the same as above.
         *
         * Tree 3 (Not a mirror of Tree 1):
         *        1
         *       / \
         *      2   3
         *     / \
         *    4   5
         */
        System.out.println("--- Test Case 2: Trees are not mirrors ---");
        BinaryTreeNode<Integer> rootC = new BinaryTreeNode<>(1);
        rootC.setLeft(new BinaryTreeNode<>(2));
        rootC.setRight(new BinaryTreeNode<>(3));
        rootC.getLeft().setLeft(new BinaryTreeNode<>(4));
        rootC.getLeft().setRight(new BinaryTreeNode<>(5));

        System.out.println("Are trees mirrors? " + checker.areMirrors(rootA, rootC)); // Expected: false
        System.out.println();

        // --- Test Case 3: One practice.tree is null ---
        System.out.println("--- Test Case 3: One practice.tree is null ---");
        System.out.println("Are trees mirrors? " + checker.areMirrors(rootA, null)); // Expected: false
        System.out.println();
    }
}