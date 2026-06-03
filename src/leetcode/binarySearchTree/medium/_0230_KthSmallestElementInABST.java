package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 230: Kth Smallest Element in a BST
 *
 * Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.
 *
 * Link: <a href="https://leetcode.com/problems/kth-smallest-element-in-a-bst/">...</a>
 *
 */
public class _0230_KthSmallestElementInABST {

    private int count = 0;
    private int result = 0;

    public int kthSmallest(TreeNode root, int k) {
        findKthSmall(root, k);
        return result;
    }
    private void findKthSmall(TreeNode root, int k){
        if(root == null){
            return;
        }
        findKthSmall(root.left, k);
        count++;
        if(count == k){
            result = root.val;
            return;
        }
        findKthSmall(root.right, k);
    }

    public static void main(String[] args) {
        _0230_KthSmallestElementInABST solution = new _0230_KthSmallestElementInABST();

        // Test Case 1
        //       3
        //      / \
        //     1  4
        //      \
        //       2
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(1);
        root1.right = new TreeNode(4);
        root1.left.right = new TreeNode(2);
        int k1 = 1;
        System.out.println("Test Case 1 Result: " + solution.kthSmallest(root1, k1)); // Expected: 1

        // Test Case 2
        //       5
        //      / \
        //     3   6
        //    / \
        //   2   4
        //  /
        // 1
        TreeNode root2 = new TreeNode(5);
        root2.left = new TreeNode(3);
        root2.right = new TreeNode(6);
        root2.left.left = new TreeNode(2);
        root2.left.right = new TreeNode(4);
        root2.left.left.left = new TreeNode(1);
        int k2 = 3;
        System.out.println("Test Case 2 Result: " + solution.kthSmallest(root2, k2)); // Expected: 3
    }
}
