package leetcode.binarySearchTree.medium;

import leetcode.binaryTree.TreeNode;

public class _98_IsValidBST {
    Integer prev;
    public boolean isValidBST(TreeNode root) {
        prev = null;
        return isBST(root);
    }
    // This is inorder traversal and comparing that perv value should be smaller than current value
    // BST property
    private boolean isBST(TreeNode root){
        if(root == null){
            return true;
        }
        if(!isBST(root.left)){
            return false;
        }
        if(prev != null && root.val <= prev){
            return false;
        }
        prev = root.val;
        return isBST(root.right);
    }

    // Alternate coding
    public boolean isValidBST_2(TreeNode root){
        return isValid(root, null, null);
    }
    boolean isValid(TreeNode root, Integer min, Integer max){
        if(root == null){
            return true;
        }
        if(min != null && root.val <= min){
            return false;
        }
        if(max != null && root.val >= max){
            return false;
        }
        return isValid(root.left, min, root.val) && isValid(root.right, root.val, max);
    }
}
