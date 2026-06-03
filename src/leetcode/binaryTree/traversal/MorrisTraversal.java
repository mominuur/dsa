package leetcode.binaryTree.traversal;

import leetcode.binaryTree.TreeNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implements the Morris Traversal algorithm for binary trees.
 * <p>
 * Morris Traversal allows for an in-order traversal of a binary tree without using recursion or a stack,
 * achieving O(1) space complexity (excluding the result list). It works by temporarily modifying the tree
 * to create links from right children of predecessor nodes back to the current node, allowing the traversal
 * to return to the correct place after visiting the left subtree.
 */
public class MorrisTraversal {

    /**
     * Performs an in-order traversal of a binary tree using the Morris Traversal algorithm.
     *
     * @param root The root of the binary tree.
     * @return A list of integers representing the in-order traversal of the tree.
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // If there is no left child, visit the current node and move to the right child.
                result.add(current.val);
                current = current.right;
            } else {
                // If there is a left child, find the in-order predecessor.
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // The predecessor's right child is null, so create a temporary link to the current node.
                    predecessor.right = current;
                    // Move to the left child to continue exploring.
                    current = current.left;
                } else {
                    // The predecessor's right child already points to the current node, meaning we have returned from the left subtree.
                    predecessor.right = null; // Remove the temporary link.
                    result.add(current.val); // Visit the current node.
                    current = current.right; // Move to the right child.
                }
            }
        }
        return result;
    }

    /**
     * Performs a pre-order traversal of a binary tree using the Morris Traversal algorithm.
     * <p>
     * In pre-order traversal (Root, Left, Right), the node is visited before its children.
     * In the Morris algorithm, this means visiting the node right before moving to its left subtree.
     *
     * @param root The root of the binary tree.
     * @return A list of integers representing the pre-order traversal of the tree.
     */
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // If there is no left child, visit the current node and move to the right.
                result.add(current.val);
                current = current.right;
            } else {
                // If there is a left child, find the in-order predecessor.
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // This is the first time we're seeing this node on this path.
                    // Visit the node (pre-order) and create the temporary link.
                    result.add(current.val);
                    predecessor.right = current;
                    current = current.left;
                } else {
                    // The link already exists, meaning we have returned from the left subtree.
                    // Remove the temporary link and move to the right.
                    predecessor.right = null;
                    current = current.right;
                }
            }
        }
        return result;
    }

    /**
     * Performs a post-order traversal of a binary tree using a modified Morris Traversal.
     * <p>
     * This implementation achieves post-order traversal (Left, Right, Root) by first performing
     * a modified pre-order traversal (Root, Right, Left) and then reversing the result.
     * This is a common and elegant way to implement Morris post-order traversal.
     *
     * @param root The root of the binary tree.
     * @return A list of integers representing the post-order traversal of the tree.
     */
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode temp = root;
        while (temp != null) {
            if (temp.right == null) {
                result.add(temp.val);
                temp = temp.left;
            } else {
                TreeNode successor = temp.right;
                while (successor.left != null && successor.left != temp) {
                    successor = successor.left;
                }
                if (successor.left == null) {
                    result.add(temp.val);
                    successor.left = temp;
                    temp = temp.right;
                } else {
                    successor.left = null;
                    temp = temp.left;
                }
            }
        }
        Collections.reverse(result);
        return result;
    }

    public static void main(String[] args) {
        MorrisTraversal morris = new MorrisTraversal();

        // Test Case 1:
        //       4
        //      / \
        //     2   5
        //    / \
        //   1   3
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        System.out.println("Test Case 1 Tree:");
        System.out.println("In-order traversal:  " + morris.inorderTraversal(root));
        // Expected output: [1, 2, 3, 4, 5]

        System.out.println("Pre-order traversal: " + morris.preorderTraversal(root));
        // Expected output: [4, 2, 1, 3, 5]

        System.out.println("Post-order traversal:" + morris.postorderTraversal(root));
        // Expected output: [1, 3, 2, 5, 4]
    }
}
