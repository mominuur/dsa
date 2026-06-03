package leetcode.binaryTree.medium;

import leetcode.binaryTree.TreeNode;
/**
 * LeetCode 114: Flatten Binary Tree to Linked List
 * <p>
 * Given the root of a binary tree, flatten the tree into a "linked list":
 * <ul>
 *     <li>The "linked list" should use the same TreeNode class.</li>
 *     <li>The right child pointer points to the next node in the list.</li>
 *     <li>The left child pointer is always null.</li>
 *     <li>The "linked list" should be in the same order as a pre-order traversal of the binary tree.</li>
 * </ul>
 * <p>
 * Link: <a href="https://leetcode.com/problems/flatten-binary-tree-to-linked-list/description/"></a>
 */
public class _0114_FlattenBinaryTreeToLinkedList {
    // This instance variable holds the previously processed node in the recursive approach.
    // Note: Using an instance variable can lead to issues if the same instance of this class
    // is used to flatten multiple trees. A helper method passing `prev` as a parameter
    // or returning it would be a safer design in a multithreaded or reusable context.
    TreeNode prev = null;

    /**
     * Flattens the tree using a recursive, reversed pre-order traversal.
     * Algorithm (Post-order traversal: Right, Left, Root):
     * 1. Recursively flatten the right subtree.
     * 2. Recursively flatten the left subtree.
     * 3. After the recursions, `prev` points to the head of the already flattened right part. We set the current root's right to `prev`, it's left to null, and update `prev` to be the current root.
     * This effectively builds the list backwards.
     *
     * @param root The root of the binary tree to flatten.
     */
    public void flatten(TreeNode root) {
        if(root == null){
            return;
        }
        flatten(root.right);
        flatten(root.left);

        // After flattening the right and left subtrees,
        // `prev` will be the head of the flattened right subtree.
        // We wire the current root to be the new head of the list.
        root.right = prev;
        root.left = null;

        // Update prev to the current root for the next node in the recursion.
        prev = root;
    }

    /**
     * Flattens the tree iteratively using O(1) space (Morris Traversal based).
     * Algorithm:
     * 1. Start with the current node as the root.
     * 2. While the current node is not null:
     *    a. If it has a left child, find the rightmost node (predecessor) in the left subtree.
     *    b. Rewire the pointers: Make the predecessor's right child point to the current node's right child.
     *    c. Move the entire left subtree to be the right child of the current node.
     *    d. Set the current node's left child to null.
     *    e. Move to the next node, which is now the right child.
     */
    public void efficientFlatten(TreeNode root){
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left != null) {
                // 1. Find the rightmost node in the left subtree
                TreeNode runner = curr.left;
                while (runner.right != null) {
                    runner = runner.right;
                }

                // 2. Wire the original right subtree to the end of the left subtree
                runner.right = curr.right;

                // 3. Move left subtree to the right
                curr.right = curr.left;
                curr.left = null;
            }
            // 4. Move to the next node (which is now always to the right)
            curr = curr.right;
        }
    }

    /**
     * Prints the tree structure using pre-order traversal for debugging.
     * @param root The root of the tree.
     */
    static void printPreOrder(TreeNode root){
        if(root == null){
            System.out.print("null ");
        }else{
            System.out.print(root.val + " ");
            printPreOrder(root.left);
            printPreOrder(root.right);
        }
    }

    /**
     * Prints the flattened list by following the right pointers.
     * @param root The head of the flattened list.
     */
    static void printFlattenedList(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            if (curr.left != null) {
                // This should not happen in a correctly flattened tree.
                System.out.print("[Error: left child is not null!]");
                break;
            }
            curr = curr.right;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // --- Test Case 1: Recursive flatten() ---
        System.out.println("--- Testing Recursive flatten() ---");
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(6);

        System.out.print("Original Tree (Pre-order): ");
        printPreOrder(root);
        System.out.println();

        _0114_FlattenBinaryTreeToLinkedList flattener = new _0114_FlattenBinaryTreeToLinkedList();
        flattener.flatten(root);

        System.out.print("Flattened List: ");
        printFlattenedList(root);
        System.out.println();

        // --- Test Case 2: Iterative efficientFlatten() ---
        System.out.println("--- Testing Iterative efficientFlatten() ---");
        TreeNode root2 = new TreeNode(1, new TreeNode(2, new TreeNode(3), new TreeNode(4)), new TreeNode(5, null, new TreeNode(6)));
        System.out.print("Original Tree (Pre-order): ");
        printPreOrder(root2);
        System.out.println();
        flattener.efficientFlatten(root2);
        System.out.print("Flattened List: ");
        printFlattenedList(root2);
    }
}
