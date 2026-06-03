package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

public class _006_AreStructurallySameTrees {
    public <T> boolean areStructurallySame(BinaryTreeNode<T> root1, BinaryTreeNode<T> root2){
        if(root1 == null && root2 == null){
            return true;
        }
        if(root1 == null || root2 == null){
            return false;
        }
        return (root1.getData().equals(root2.getData()) && areStructurallySame(root1.getLeft(), root2.getLeft()) && areStructurallySame(root1.getRight(), root2.getRight()));
    }

    public static void main(String[] args) {
        _006_AreStructurallySameTrees checker = new _006_AreStructurallySameTrees();

        // --- Test Case 1: Identical Trees ---
        /*
         *      Tree 1         Tree 2
         *        10             10
         *       /  \           /  \
         *      20  30         20  30
         */
        System.out.println("--- Test Case 1: Identical Trees ---");
        BinaryTreeNode<Integer> root1a = new BinaryTreeNode<>(10);
        root1a.setLeft(new BinaryTreeNode<>(20));
        root1a.setRight(new BinaryTreeNode<>(30));

        BinaryTreeNode<Integer> root1b = new BinaryTreeNode<>(10);
        root1b.setLeft(new BinaryTreeNode<>(20));
        root1b.setRight(new BinaryTreeNode<>(30));

        System.out.println("Expected: true");
        System.out.println("Actual:   " + checker.areStructurallySame(root1a, root1b));
        System.out.println();

        // --- Test Case 2: Structurally Same, Different Data ---
        /*
         *      Tree 1         Tree 2
         *        10             10
         *       /  \           /  \
         *      20  30         20  99  <-- Different Data
         */
        System.out.println("--- Test Case 2: Structurally Same, Different Data ---");
        BinaryTreeNode<Integer> root2a = new BinaryTreeNode<>(10);
        root2a.setLeft(new BinaryTreeNode<>(20));
        root2a.setRight(new BinaryTreeNode<>(30));

        BinaryTreeNode<Integer> root2b = new BinaryTreeNode<>(10);
        root2b.setLeft(new BinaryTreeNode<>(20));
        root2b.setRight(new BinaryTreeNode<>(99)); // Different data

        System.out.println("Expected: false");
        System.out.println("Actual:   " + checker.areStructurallySame(root2a, root2b));
        System.out.println();

        // --- Test Case 3: Structurally Different ---
        /*
         *      Tree 1         Tree 2
         *        10             10
         *       /  \           /
         *      20  30         20
         */
        System.out.println("--- Test Case 3: Structurally Different ---");
        BinaryTreeNode<Integer> root3a = new BinaryTreeNode<>(10);
        root3a.setLeft(new BinaryTreeNode<>(20));
        root3a.setRight(new BinaryTreeNode<>(30));

        BinaryTreeNode<Integer> root3b = new BinaryTreeNode<>(10);
        root3b.setLeft(new BinaryTreeNode<>(20));

        System.out.println("Expected: false");
        System.out.println("Actual:   " + checker.areStructurallySame(root3a, root3b));
        System.out.println();

        // --- Test Case 4: One Tree is Null ---
        System.out.println("--- Test Case 4: One Tree is Null ---");
        BinaryTreeNode<Integer> root4a = new BinaryTreeNode<>(10);
        System.out.println("Expected: false");
        System.out.println("Actual:   " + checker.areStructurallySame(root4a, null));
        System.out.println();

        // --- Test Case 5: Both Trees are Null ---
        System.out.println("--- Test Case 5: Both Trees are Null ---");
        System.out.println("Expected: true");
        System.out.println("Actual:   " + checker.areStructurallySame(null, null));
        System.out.println();

        // --- Test Case 6: Complex Identical Trees ---
        System.out.println("--- Test Case 6: Complex Identical Trees ---");
        BinaryTreeNode<Integer> root6a = new BinaryTreeNode<>(1);
        root6a.setLeft(new BinaryTreeNode<>(2));
        root6a.getLeft().setRight(new BinaryTreeNode<>(3));

        BinaryTreeNode<Integer> root6b = new BinaryTreeNode<>(1);
        root6b.setLeft(new BinaryTreeNode<>(2));
        root6b.getLeft().setRight(new BinaryTreeNode<>(3));

        System.out.println("Expected: true");
        System.out.println("Actual:   " + checker.areStructurallySame(root6a, root6b));
        System.out.println();
    }
}