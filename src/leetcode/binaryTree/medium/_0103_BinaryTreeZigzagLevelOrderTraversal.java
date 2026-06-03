package leetcode.binaryTree.medium;

import leetcode.binaryTree.TreeNode;
import java.util.*;

/**
 * LeetCode 103: Binary Tree Zigzag Level Order Traversal
 * <p>
 * Given the root of a binary practice.tree, return the zigzag level order traversal of its nodes' values.
 * (i.e., from left to right, then right to left for the next level and alternate between).
 * <p>
 * Link: <a href="https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/"></a>
 */
public class _0103_BinaryTreeZigzagLevelOrderTraversal {

    /**
     * Performs a zigzag level order traversal of a binary practice.tree.
     * This method uses a standard level-order traversal with a queue, but reverses the order
     * of nodes for every other level to create the zigzag effect.
     *
     * @param root The root of the binary practice.tree.
     * @return A list of lists, where each inner list contains the node values for a level in zigzag order.
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                currentLevel.add(currentNode.val);

                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }

            if (!leftToRight) {
                Collections.reverse(currentLevel);
            }

            result.add(currentLevel);
            leftToRight = !leftToRight;
        }

        return result;
    }

    public static void main(String[] args) {
        _0103_BinaryTreeZigzagLevelOrderTraversal solution = new _0103_BinaryTreeZigzagLevelOrderTraversal();

        // Test Case 1
        //       3
        //      / \
        //     9  20
        //       /  \
        //      15   7
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);

        List<List<Integer>> result1 = solution.zigzagLevelOrder(root1);
        System.out.println("Test Case 1 Result: " + result1);
        // Expected: [[3], [20, 9], [15, 7]]

        // Test Case 2
        //       1
        //      / \
        //     2   3
        //    /     \
        //   4       5
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.right.right = new TreeNode(5);

        List<List<Integer>> result2 = solution.zigzagLevelOrder(root2);
        System.out.println("Test Case 2 Result: " + result2);
        // Expected: [[1], [3, 2], [4, 5]]
        
        // Test Case 3: Empty Tree
        List<List<Integer>> result3 = solution.zigzagLevelOrder(null);
        System.out.println("Test Case 3 (Empty Tree): " + result3);
        // Expected: []
    }
}
