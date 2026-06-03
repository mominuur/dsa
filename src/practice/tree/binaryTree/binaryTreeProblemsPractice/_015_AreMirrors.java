package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;

public class _015_AreMirrors {

    public <T> boolean areMirrors(BinaryTreeNode<T> root1, BinaryTreeNode<T> root2) {
        if(root1 == null && root2 == null){
            return true;
        }
        if(root1 == null || root2 == null){
            return false;
        }
        if(!root1.getData().equals(root2.getData())){
            return false;
        }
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