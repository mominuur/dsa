package practice.tree.binaryTree.traversal;

import practice.tree.binaryTree.BinaryTreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class LevelOrderTraversal<T> {
    public List<T> levelOrder(BinaryTreeNode<T> root){
        List<T> result = new ArrayList<>();
        // Always handle the null root case first.
        if (root == null) {
            return result;
        }

        Queue<BinaryTreeNode<T>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()){
            BinaryTreeNode<T> poll = queue.poll();
            result.add(poll.getData());

            if(poll.getLeft() != null){
                queue.offer(poll.getLeft());
            }

            if(poll.getRight() != null){
                queue.offer(poll.getRight());
            }
        }
        return result;
    }

    public List<List<T>> levelOrderGroupedByLevel(BinaryTreeNode<T> root){
        List<List<T>> result = new ArrayList<>();
        // 1. Handle the null root edge case.
        if (root == null) {
            return result;
        }

        Queue<BinaryTreeNode<T>>  queue = new LinkedList<>();
        queue.offer(root);
        queue.offer(null); // Use null as a level separator (sentinel).

        List<T> currentLevel = new ArrayList<>();

        while (! queue.isEmpty()){
            BinaryTreeNode<T> poll = queue.poll();

            if(poll != null){
                // Add the node to the list for the current level.
                currentLevel.add(poll.getData());

                // Add children to the queue for the next level.
                if(poll.getLeft() != null){
                    queue.offer(poll.getLeft());
                }
                if(poll.getRight() != null){
                    queue.offer(poll.getRight());
                }
            }else{
                // We've hit the end of a level.
                result.add(currentLevel);
                currentLevel = new ArrayList<>();

                // If the queue is not empty, it means there are nodes for the next level.
                // Add a new null marker for the end of that next level.
                if(!queue.isEmpty()) {
                    queue.offer(null);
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

        LevelOrderTraversal<Integer> traversal = new LevelOrderTraversal<>();

        // Test the basic level-order traversal
        List<Integer> result1 = traversal.levelOrder(root);
        System.out.println("Level Order (single list): " + result1);
        // Expected Output: [1, 2, 3, 4, 5, 6]

        // Test the level-order traversal grouped by level
        List<List<Integer>> result2 = traversal.levelOrderGroupedByLevel(root);
        System.out.println("Level Order (grouped by level): " + result2);
        // Expected Output: [[1], [2, 3], [4, 5, 6]]
    }
}