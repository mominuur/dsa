package practice.tree.binaryTree.traversal;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.*;

/**
 * This class provides different methods to perform a post-order traversal on a binary practice.tree.
 * Post-order traversal visits nodes in the following order: Left -> Right -> Root.
 */
public class PostOrderTraversal<T> {
    /**
     * Performs a post-order traversal of a binary practice.tree using recursion.
     *
     * @param root The root of the binary practice.tree.
     * @return A list of integers representing the nodes' data in post-order.
     */
    public List<T> posOrderTraversalRecursive(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        posOrderTraversalRecursiveHelper(root, result);
        return result;
    }

    /**
     * Helper method for the recursive post-order traversal.
     *
     * @param root   The current node in the traversal.
     * @param result The list to store the traversal result.
     */
    private void posOrderTraversalRecursiveHelper(BinaryTreeNode<T> root, List<T> result) {
        // Base case: if the node is null, we've reached the end of a branch.
        if(root == null){
            return;
        }
        // 1. Traverse the left subtree.
        posOrderTraversalRecursiveHelper(root.getLeft(), result);
        // 2. Traverse the right subtree.
        posOrderTraversalRecursiveHelper(root.getRight(), result);
        // 3. Visit the root node.
        result.add(root.getData());
    }

    /**
     * Performs an iterative post-order traversal using two stacks.
     * The idea is to perform a modified pre-order traversal (Root, Right, Left)
     * and push the nodes onto a second stack. Popping from the second stack gives the post-order traversal.
     *
     * @param root The root of the binary practice.tree.
     * @return A list of integers representing the nodes' data in post-order.
     */
    public List<T> postOrderWithTwoStacks(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        Stack<BinaryTreeNode<T>> stack1 = new Stack<>();
        Stack<BinaryTreeNode<T>> stack2 = new Stack<>();

        // Push the root node to the first stack.
        stack1.push(root);

        // This loop processes nodes in a pre-order-like manner (Root, Right, Left)
        // and stores them in stack2.
        while (!stack1.isEmpty()){
            BinaryTreeNode<T> currentNode = stack1.pop();
            // Push the current node to stack2. This will reverse the order.
            stack2.push(currentNode);

            // Push left child first, so it's processed after the right child.
            if(currentNode.getLeft() != null){
                stack1.push(currentNode.getLeft());
            }
            // Push right child second, so it's processed before the left child.
            if(currentNode.getRight() != null){
                stack1.push(currentNode.getRight());
            }
        }

        // Now, stack2 contains the nodes in post-order. Pop them and add to the result list.
        while (!stack2.isEmpty()){
            result.add(stack2.pop().getData());
        }
        return result;
    }

    /**
     * Performs an iterative post-order traversal using a single stack.
     * This method is more complex as it needs to keep track of the last visited node
     * to decide whether to traverse the right subtree or process the current node.
     *
     * @param root The root of the binary practice.tree.
     * @return A list of integers representing the nodes' data in post-order.
     */
    public List<T> postOrderWithSingleStack(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        if(root == null){
            return result;
        }

        Stack<BinaryTreeNode<T>> stack = new Stack<>();
        BinaryTreeNode<T> currentNode = root;
        BinaryTreeNode<T> lastVisitedNode = null;

        while (currentNode != null || !stack.isEmpty()){
            // Go as far left as possible, pushing nodes onto the stack.
            if(currentNode != null){
                stack.push(currentNode);
                currentNode = currentNode.getLeft();
            }else{
                // We can't go left anymore. Look at the node on top of the stack.
                BinaryTreeNode<T> peekNode = stack.peek();
                // If the right child exists and has not been visited yet,
                // move to the right child.
                if(peekNode.getRight() != null && peekNode.getRight() != lastVisitedNode){
                    currentNode = peekNode.getRight();
                }else{
                    // If there's no right child or the right child has already been visited,
                    // it's time to process the peekNode.
                    result.add(peekNode.getData());
                    lastVisitedNode = peekNode;
                    // Pop the node from the stack as it has been processed.
                    stack.pop();
                }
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

        PostOrderTraversal<Integer> traversal = new PostOrderTraversal<>();

        List<Integer> result = traversal.posOrderTraversalRecursive(root);
        System.out.println(result);

        List<Integer> result2 = traversal.postOrderWithTwoStacks(root);
        System.out.println(result2);

        List<Integer> result3 = traversal.postOrderWithSingleStack(root);
        System.out.println(result3);
    }
}