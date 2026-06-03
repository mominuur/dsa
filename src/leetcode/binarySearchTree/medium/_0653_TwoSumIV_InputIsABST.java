package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 653: Two Sum IV - Input is a BST
 *
 * Given the root of a Binary Search Tree and a target number k, return true if there exist two elements in the BST such that their sum is equal to the given target.
 *
 * Link: <a href="https://leetcode.com/problems/two-sum-iv-input-is-a-bst/">...</a>
 *
 */
public class _0653_TwoSumIV_InputIsABST {

    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> set = new HashSet<>();
        return find(root, k, set);
    }

    private boolean find(TreeNode root, int k, Set<Integer> set) {
        if (root == null) {
            return false;
        }
        if (set.contains(k - root.val)) {
            return true;
        }
        set.add(root.val);
        return find(root.left, k, set) || find(root.right, k, set);
    }

    public static void main(String[] args) {
        _0653_TwoSumIV_InputIsABST solution = new _0653_TwoSumIV_InputIsABST();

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
