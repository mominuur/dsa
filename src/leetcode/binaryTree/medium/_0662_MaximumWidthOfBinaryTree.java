package leetcode.binaryTree.medium;

import leetcode.binaryTree.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 662: Maximum Width of Binary Tree
 * <p>
 * Given the root of a binary tree, return the maximum width of the given tree.
 * The maximum width of a tree is the maximum width among all levels.
 * The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes),
 * where the null nodes between the end-nodes are also counted into the length calculation.
 * <p>
 * Link: <a href="https://leetcode.com/problems/maximum-width-of-binary-tree/">...</a>
 */
public class _0662_MaximumWidthOfBinaryTree {

    /**
     * Calculates the maximum width of a binary tree.
     * This method uses a level-order traversal (_1_BFS). Each node is stored in the queue
     * along with its position index in a conceptual full binary tree. The width of each
     * level is calculated as the difference between the indices of the rightmost and
     * leftmost nodes, plus one.
     *
     * @param root The root of the binary tree.
     * @return The maximum width of the tree.
     */
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0));
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int levelStart = queue.peek().index;
            int currentMin = 0, currentMax = 0;

            for (int i = 0; i < levelSize; i++) {
                Pair current = queue.poll();
                TreeNode node = current.node;
                int index = current.index - levelStart; // Normalize index to prevent overflow

                if (i == 0) {
                    currentMin = index;
                }
                if (i == levelSize - 1) {
                    currentMax = index;
                }

                if (node.left != null) {
                    queue.offer(new Pair(node.left, 2 * index + 1));
                }
                if (node.right != null) {
                    queue.offer(new Pair(node.right, 2 * index + 2));
                }
            }
            maxWidth = Math.max(maxWidth, currentMax - currentMin + 1);
        }
        return maxWidth;
    }

    // Helper class to store a node and its index.
    static class Pair {
        TreeNode node;
        int index;

        Pair(TreeNode node, int index) {
            this.node = node;
            this.index = index;
        }
    }

    public static void main(String[] args) {
        _0662_MaximumWidthOfBinaryTree solution = new _0662_MaximumWidthOfBinaryTree();

        // Test Case 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(3);
        root1.right = new TreeNode(2);
        root1.left.left = new TreeNode(5);
        root1.left.right = new TreeNode(3);
        root1.right.right = new TreeNode(9);
        System.out.println("Test Case 1 Width: " + solution.widthOfBinaryTree(root1)); // Expected: 4

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(3);
        root2.left.left = new TreeNode(5);
        root2.left.right = new TreeNode(3);
        System.out.println("Test Case 2 Width: " + solution.widthOfBinaryTree(root2)); // Expected: 2
    }
}
