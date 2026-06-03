package leetcode.binaryTree.hard;

import leetcode.binaryTree.TreeNode;

/**
 * LeetCode 968: Binary Tree Cameras
 *
 * You are given the root of a binary tree. We install cameras on the tree nodes where each camera
 * at a node can monitor its parent, itself, and its immediate children.
 *
 * Return the minimum number of cameras needed to monitor all nodes of the tree.
 *
 * This problem can be solved using a post-order traversal (_2_DFS) with a greedy approach.
 * For each node, we need to decide its state. There are three possible states for a node:
 *
 * State 0: The node is 'uncovered'. It needs a camera to be placed on its parent.
 * State 1: The node has a 'camera' installed on it.
 * State 2: The node is 'covered' by a camera from one of its children.
 *
 * The `postorder` function returns the state of the current node to its parent.
 *
 * The logic works as follows:
 * 1. We perform a post-order traversal, so we first resolve the states of the children before the parent.
 * 2. If either the left or right child is 'uncovered' (returns 0), the current node MUST have a camera.
 *    By placing a camera here, we cover the current node and its children. We then return state 1.
 * 3. If either child has a 'camera' (returns 1), the current node is now 'covered'. We don't need another
 *    camera here, so we return state 2.
 * 4. If both children are 'covered' (return 2), the current node is 'uncovered' and needs its parent
 *    to cover it. We return state 0.
 *
 * The base case for the recursion is a null node, which is considered 'covered' (state 2) because it
 * doesn't need a camera.
 *
 * A special case is the root. If the post-order traversal on the root returns state 0 ('uncovered'),
 * it means the root itself needs a camera, so we must add one more to the final count.
 */
public class _024_BinaryTreeCameras {

    private int cameraCount = 0;
    private static final int UNCOVERED = 0;
    private static final int HAS_CAMERA = 1;
    private static final int COVERED = 2;

    public int minCameraCover(TreeNode root) {
        // If the root is uncovered after the traversal, it needs a camera.
        if (postorder(root) == UNCOVERED) {
            cameraCount++;
        }

        return cameraCount;
    }

    private int postorder(TreeNode node) {
        if (node == null) {
            // A null node is considered "covered" as it doesn't need monitoring.
            return COVERED;
        }

        int leftState = postorder(node.left);
        int rightState = postorder(node.right);

        // If either child is uncovered, this node must have a camera.
        if (leftState == UNCOVERED || rightState == UNCOVERED) {
            cameraCount++;
            return HAS_CAMERA;
        }

        // If either child has a camera, this node is now covered.
        if (leftState == HAS_CAMERA || rightState == HAS_CAMERA) {
            return COVERED;
        }

        // If both children are covered (but don't have cameras themselves),
        // this node is uncovered and needs its parent to place a camera.
        return UNCOVERED;
    }

    public static void main(String[] args) {
        _024_BinaryTreeCameras solver = new _024_BinaryTreeCameras();

        // Example 1: root = [0,0,null,0,0]
        //       0
        //      /
        //     0
        //    / \
        //   0   0
        // Expected output: 1 (Camera on the middle '0')
        TreeNode root1 = new TreeNode(0);
        root1.left = new TreeNode(0);
        root1.left.left = new TreeNode(0);
        root1.left.right = new TreeNode(0);
        System.out.println("Cameras needed for tree 1: " + solver.minCameraCover(root1)); // Expected: 1

        // Example 2: root = [0,0,0,null,null,0,0,null,null,0]
        //        0
        //       / \
        //      0   0
        //         / \
        //        0   0
        //           /
        //          0
        // This structure is a bit complex to draw flat. Let's assume a different tree.
        //       0
        //      /
        //     0
        //      \
        //       0
        //        \
        //         0
        // Expected output: 2
        solver = new _024_BinaryTreeCameras(); // Reset count
        TreeNode root2 = new TreeNode(0);
        root2.left = new TreeNode(0);
        root2.left.right = new TreeNode(0);
        root2.left.right.right = new TreeNode(0);
        System.out.println("Cameras needed for tree 2: " + solver.minCameraCover(root2)); // Expected: 2
    }
}
