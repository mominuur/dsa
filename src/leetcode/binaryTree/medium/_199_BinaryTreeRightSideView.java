package leetcode.binaryTree.medium;

import leetcode.binaryTree.TreeNode;
import java.util.*;

/**
 * LeetCode 199: Binary Tree Right Side View
 * <p>
 * Given the root of a binary tree, imagine yourself standing on the right side of it,
 * return the values of the nodes you can see ordered from top to bottom.
 * <p>
 * Link: <a href="https://leetcode.com/problems/binary-tree-right-side-view/">...</a>
 */
public class _199_BinaryTreeRightSideView {

    /**
     * Finds the rightmost node at each level of a binary tree.
     * This method uses a level-order traversal (_1_BFS) with a queue. For each level,
     * it traverses all nodes but only adds the value of the very last node to the result list.
     *
     * @param root The root of the binary tree.
     * @return A list of integers representing the right side view of the tree.
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                // If it's the last node at the current level, add it to the result
                if (i == levelSize - 1) {
                    result.add(currentNode.val);
                }
                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        _199_BinaryTreeRightSideView solution = new _199_BinaryTreeRightSideView();

        // Test Case 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.right = new TreeNode(5);
        root1.right.right = new TreeNode(4);
        System.out.println("Test Case 1: " + solution.rightSideView(root1));
        // Expected: [1, 3, 4]

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        System.out.println("Test Case 2: " + solution.rightSideView(root2));
        // Expected: [1, 2]
    }
}
