package practice.tree.binaryTree.traversal;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Deque;
import java.util.ArrayDeque;

/**
 * This class provides methods to perform an in-order traversal on a binary practice.tree.
 * In-order traversal visits nodes in the following order: Left -> Root -> Right.
 * For a Binary Search Tree (BST), this traversal visits the nodes in ascending order.
 */
public class InOrderTraversal<T> {
    /**
     * Performs an in-order traversal of a binary practice.tree using recursion.
     * This is the public-facing method that initializes the process.
     *
     * @param root The root node of the binary practice.tree.
     * @return A list of integers representing the in-order traversal of the practice.tree.
     */
    public List<T> inorderRecursive(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    /**
     * A private helper method for the recursive in-order traversal.
     * It traverses the practice.tree in Left -> Root -> Right order.
     *
     * @param node The current node in the traversal.
     * @param result The list to which the node data is added.
     */
    private void inorderHelper(BinaryTreeNode<T> node, List<T> result){
        // Base case: if the node is null, we've reached the end of a branch.
        if(node == null){
            return;
        }
        // 1. Traverse the left subtree.
        inorderHelper(node.getLeft(), result);
        // 2. Visit the root node.
        result.add(node.getData());
        // 3. Traverse the right subtree.
        inorderHelper(node.getRight(), result);
    }

    /**
     * Performs an in-order traversal of a binary practice.tree using an iterative approach with a stack.
     *
     * @param root The root node of the binary practice.tree.
     * @return A list of integers representing the in-order traversal of the practice.tree.
     */
    public List<T> inorderIterative(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        // If the practice.tree is empty, return an empty list.
        if(root == null){
            return result;
        }
        // Using Deque is preferred over Stack for stack operations
        Deque<BinaryTreeNode<T>> stack = new ArrayDeque<>();
        BinaryTreeNode<T> currentNode = root;

        // Loop until the current node is null and the stack is empty.
        while(currentNode != null || !stack.isEmpty()){
            // Go as far left as possible, pushing nodes onto the stack along the way.
            if(currentNode != null){
                stack.push(currentNode);
                currentNode = currentNode.getLeft();
            }else{
                // Backtrack: if we can't go further left, pop a node from the stack.
                currentNode = stack.pop();
                // Visit the popped node by adding its data to the result.
                result.add(currentNode.getData());
                // Now, try to traverse the right subtree of the popped node.
                currentNode = currentNode.getRight();
            }
        }
        return result;
    }

    public static void main(String[] args) {

        // Let's create a sample binary practice.tree to test the traversal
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

        InOrderTraversal<Integer> traverser = new InOrderTraversal<>();

        // Test the recursive method
        System.out.println("In-order Traversal (Recursive):");
        List<Integer> recursiveResult = traverser.inorderRecursive(root);
        System.out.println(recursiveResult); // Expected: [4, 2, 5, 1, 3, 6]

        System.out.println();

        // Test the iterative method
        System.out.println("In-order Traversal (Iterative):");
        List<Integer> iterativeResult = traverser.inorderIterative(root);
        System.out.println(iterativeResult); // Expected: [4, 2, 5, 1, 3, 6]
    }
}