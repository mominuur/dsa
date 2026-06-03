package leetcode.binarySearchTree.hard;

import leetcode.binaryTree.TreeNode;

import java.util.Stack;

/**
 * LeetCode 653: Two Sum IV - Input is a BST (Space-Optimal Solution)
 *
 * Given the root of a Binary Search Tree and a target number k, return true if there exist two elements in the BST such that their sum is equal to the given target.
 *
 * This solution uses O(h) space, where h is the height of the tree.
 *
 * Link: <a href="https://leetcode.com/problems/two-sum-iv-input-is-a-bst/">...</a>
 *
 */
public class _0653_TwoSumIV_InputIsABST_Optimal {

    public boolean findTarget(TreeNode root, int k) {
        if (root == null) {
            return false;
        }
        // This approach uses two iterators, one for in-order traversal (smallest to largest)
        // and another for reverse in-order traversal (largest to smallest).
        // This is similar to the two-pointer technique on a sorted array.

        // Iterator for in-order traversal (smallest to largest)
        BSTIterator l = new BSTIterator(root, false);
        // Iterator for reverse in-order traversal (largest to smallest)
        BSTIterator r = new BSTIterator(root, true);

        Integer left = l.next();
        Integer right = r.next();

        // Loop until the two pointers cross
        while (left != null && right != null && left < right) {
            int sum = left + right;
            if (sum == k) {
                // Found the pair
                return true;
            } else if (sum < k) {
                // Sum is too small, need a larger number, so move the left pointer forward
                left = l.next();
            } else {
                // Sum is too large, need a smaller number, so move the right pointer backward
                right = r.next();
            }
        }
        return false;
    }

    // Helper class for BST iteration
    class BSTIterator {
        private Stack<TreeNode> stack = new Stack<>();
        private boolean isReverse;

        public BSTIterator(TreeNode root, boolean isReverse) {
            this.isReverse = isReverse;
            pushAll(root);
        }

        public Integer next() {
            if (stack.isEmpty()) {
                return null;
            }
            TreeNode node = stack.pop();
            if (isReverse) {
                pushAll(node.left);
            } else {
                pushAll(node.right);
            }
            return node.val;
        }

        private void pushAll(TreeNode node) {
            while (node != null) {
                stack.push(node);
                if (isReverse) {
                    node = node.right;
                } else {
                    node = node.left;
                }
            }
        }
    }


    public static void main(String[] args) {
        _0653_TwoSumIV_InputIsABST_Optimal solution = new _0653_TwoSumIV_InputIsABST_Optimal();

        // Test Case 1
        //       5
        //      / \
        //     3   6
        //    / \   \
        //   2   4   7
        TreeNode root1 = new TreeNode(5);
        root1.left = new TreeNode(3);
        root1.right = new TreeNode(6);
        root1.left.left = new TreeNode(2);
        root1.left.right = new TreeNode(4);
        root1.right.right = new TreeNode(7);
        int k1 = 9;
        System.out.println("Test Case 1 Result: " + solution.findTarget(root1, k1)); // Expected: true

        // Test Case 2
        //       5
        //      / \
        //     3   6
        //    / \   \
        //   2   4   7
        TreeNode root2 = new TreeNode(5);
        root2.left = new TreeNode(3);
        root2.right = new TreeNode(6);
        root2.left.left = new TreeNode(2);
        root2.left.right = new TreeNode(4);
        root2.right.right = new TreeNode(7);
        int k2 = 28;
        System.out.println("Test Case 2 Result: " + solution.findTarget(root2, k2)); // Expected: false
    }
}
