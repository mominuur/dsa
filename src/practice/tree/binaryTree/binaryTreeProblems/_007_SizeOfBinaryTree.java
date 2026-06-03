package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _007_SizeOfBinaryTree {
    public int sizeOfBinaryTreeRecursive(BinaryTreeNode<Integer> root){
        if(root == null){
            return 0;
        }
        return (1 + sizeOfBinaryTreeRecursive(root.getLeft()) + sizeOfBinaryTreeRecursive(root.getRight()));
    }
    
    public int sizeOfBinaryTreeIterative(BinaryTreeNode<Integer> root){
        int size = 0;
        if (root == null) {
            return 0;
        }

        Queue<BinaryTreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()){
            BinaryTreeNode<Integer> poll = queue.poll();
            size++;
            if(poll.getLeft() != null){
                queue.offer(poll.getLeft());
            }if(poll.getRight() !=  null){
                queue.offer(poll.getRight());
            }
        }
            
        return size;
    }

    public static void main(String[] args) {
        _007_SizeOfBinaryTree sizer = new _007_SizeOfBinaryTree();

        // --- Test Case 1: Null Tree ---
        System.out.println("--- Test Case 1: Null Tree ---");
        System.out.println("Expected Size: 0");
        System.out.println("Actual (Recursive): " + sizer.sizeOfBinaryTreeRecursive(null));
        System.out.println("Actual (Iterative): " + sizer.sizeOfBinaryTreeIterative(null));
        System.out.println();

        // --- Test Case 2: Single Node Tree ---
        System.out.println("--- Test Case 2: Single Node Tree ---");
        BinaryTreeNode<Integer> root2 = new BinaryTreeNode<>(10);
        System.out.println("Expected Size: 1");
        System.out.println("Actual (Recursive): " + sizer.sizeOfBinaryTreeRecursive(root2));
        System.out.println("Actual (Iterative): " + sizer.sizeOfBinaryTreeIterative(root2));
        System.out.println();

        // --- Test Case 3: Complete Binary Tree ---
        /*
         *        1
         *       / \
         *      2   3
         *     / \ / \
         *    4  5 6  7
         */
        System.out.println("--- Test Case 3: Complete Binary Tree ---");
        BinaryTreeNode<Integer> root3 = new BinaryTreeNode<>(1);
        root3.setLeft(new BinaryTreeNode<>(2));
        root3.setRight(new BinaryTreeNode<>(3));
        root3.getLeft().setLeft(new BinaryTreeNode<>(4));
        root3.getLeft().setRight(new BinaryTreeNode<>(5));
        root3.getRight().setLeft(new BinaryTreeNode<>(6));
        root3.getRight().setRight(new BinaryTreeNode<>(7));
        System.out.println("Expected Size: 7");
        System.out.println("Actual (Recursive): " + sizer.sizeOfBinaryTreeRecursive(root3));
        System.out.println("Actual (Iterative): " + sizer.sizeOfBinaryTreeIterative(root3));
        System.out.println();

        // --- Test Case 4: Left-Skewed Tree ---
        /*
         *        1
         *       /
         *      2
         *     /
         *    3
         *   /
         *  4
         */
        System.out.println("--- Test Case 4: Left-Skewed Tree ---");
        BinaryTreeNode<Integer> root4 = new BinaryTreeNode<>(1);
        root4.setLeft(new BinaryTreeNode<>(2));
        root4.getLeft().setLeft(new BinaryTreeNode<>(3));
        root4.getLeft().getLeft().setLeft(new BinaryTreeNode<>(4));
        System.out.println("Expected Size: 4");
        System.out.println("Actual (Recursive): " + sizer.sizeOfBinaryTreeRecursive(root4));
        System.out.println("Actual (Iterative): " + sizer.sizeOfBinaryTreeIterative(root4));
        System.out.println();

        // --- Test Case 5: General Unbalanced Tree ---
        /*
         *        10
         *       /  \
         *      20   30
         *     /      \
         *    40       50
         */
        System.out.println("--- Test Case 5: General Unbalanced Tree ---");
        BinaryTreeNode<Integer> root5 = new BinaryTreeNode<>(10);
        root5.setLeft(new BinaryTreeNode<>(20));
        root5.setRight(new BinaryTreeNode<>(30));
        root5.getLeft().setLeft(new BinaryTreeNode<>(40));
        root5.getRight().setRight(new BinaryTreeNode<>(50));
        System.out.println("Expected Size: 5");
        System.out.println("Actual (Recursive): " + sizer.sizeOfBinaryTreeRecursive(root5));
        System.out.println("Actual (Iterative): " + sizer.sizeOfBinaryTreeIterative(root5));
        System.out.println();
    }
}