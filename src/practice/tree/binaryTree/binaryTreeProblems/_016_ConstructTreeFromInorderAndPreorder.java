package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.binaryTree.traversal.LevelOrderTraversal;
import practice.tree.visualizer.TreeVisualizer;

import java.util.HashMap;
import java.util.Map;

/**
 * This class provides a method to construct a binary practice.tree from its preorder and inorder traversals.
 */
public class _016_ConstructTreeFromInorderAndPreorder {

    /**
     * Public method to start the practice.tree construction.
     *
     * @param preorder The preorder traversal of the practice.tree.
     * @param inorder  The inorder traversal of the practice.tree.
     * @return The root of the constructed binary practice.tree.
     */
    public BinaryTreeNode<Character> buildTree(char[] preorder, char[] inorder) {
        // Populate the map with inorder values and their indices.
        Map<Character, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        // Use an array to hold the preorder index, so it can be passed by reference.
        int[] preIndex = {0};

        // Start the recursive construction process.
        return buildTreeHelper(preorder, 0, preorder.length - 1, preIndex, inorderMap);
    }

    /**
     * Recursive helper function to construct the practice.tree.
     *
     * @param preorder The preorder traversal array.
     * @param inStart  The starting index of the current segment in the inorder traversal.
     * @param inEnd    The ending index of the current segment in the inorder traversal.
     * @param preIndex A reference to the current index in the preorder array.
     * @param inorderMap A map of inorder values to their indices.
     * @return The root of the constructed subtree.
     */
    private BinaryTreeNode<Character> buildTreeHelper(char[] preorder, int inStart, int inEnd, int[] preIndex, Map<Character, Integer> inorderMap) {
        // Base case: If the current inorder segment is empty, there's no subtree to build.
        if (inStart > inEnd) {
            return null;
        }

        // The current root's value is the next element in the preorder traversal.
        char rootValue = preorder[preIndex[0]++];
        BinaryTreeNode<Character> root = new BinaryTreeNode<>(rootValue);

        // Find the index of the root in the current inorder segment.
        // Elements to the left are in the left subtree, and to the right are in the right subtree.
        int inIndex = inorderMap.get(rootValue);

        // Recursively build the left and right subtrees.
        // It's crucial to build the left subtree first because the preorder traversal
        // lists the left subtree's nodes immediately after the root.
        root.setLeft(buildTreeHelper(preorder, inStart, inIndex - 1, preIndex, inorderMap));
        root.setRight(buildTreeHelper(preorder, inIndex + 1, inEnd, preIndex, inorderMap));

        return root;
    }

    public static void main(String[] args) {
        _016_ConstructTreeFromInorderAndPreorder constructor = new _016_ConstructTreeFromInorderAndPreorder();
        LevelOrderTraversal<Character> lot = new LevelOrderTraversal<>();

        // --- Test Case 1: General Tree ---
        /*
         * Corresponding Tree:
         *         'A'
         *        /   \
         *       'B'   'C'
         *             /  \
         *            'D'   'E'
         */
        char[] preorder = {'A', 'B', 'C', 'D', 'E'};
        char[] inorder = {'B', 'A', 'D', 'C', 'E'};
        TreeVisualizer treeVisualizer = new TreeVisualizer();

        System.out.println("--- Test Case 1 ---");
        System.out.println("Preorder: ['A', 'B', 'C', 'D', 'E']");
        System.out.println("Inorder:  ['B', 'A', 'D', 'C', 'E']");

        BinaryTreeNode<Character> root = constructor.buildTree(preorder, inorder);

        System.out.println("Constructed Tree (Level Order): " + lot.levelOrder(root));
        System.out.println("Expected Level Order: ['A', 'B', 'C', 'D', 'E']");
        treeVisualizer.printTree(root);
        System.out.println();

        // --- Test Case 2: Left-skewed practice.tree ---
        /*
         * Corresponding Tree:
         *         'F'
         *        /
         *       'G'
         *      /
         *     'H'
         *    /
         *   'I'
         */
        char[] preorder2 = {'F', 'G', 'H', 'I'};
        char[] inorder2 = {'I', 'H', 'G', 'F'};
        System.out.println("--- Test Case 2 ---");
        System.out.println("Preorder: ['F', 'G', 'H', 'I']");
        System.out.println("Inorder:  ['I', 'H', 'G', 'F']");
        BinaryTreeNode<Character> root2 = constructor.buildTree(preorder2, inorder2);
        System.out.println("Constructed Tree (Level Order): " + lot.levelOrder(root2));
        System.out.println("Expected Level Order: ['F', 'G', 'H', 'I']");
        treeVisualizer.printTree(root2);
        System.out.println();
        
        // --- Test Case 3: Right-skewed practice.tree ---
        /*
         * Corresponding Tree:
         *         'J'
         *          \
         *           'K'
         *            \
         *             'L'
         *              \
         *               'M'
         */
        char[] preorder3 = {'J', 'K', 'L', 'M'};
        char[] inorder3 = {'J', 'K', 'L', 'M'};
        System.out.println("--- Test Case 3 ---");
        System.out.println("Preorder: ['J', 'K', 'L', 'M']");
        System.out.println("Inorder:  ['J', 'K', 'L', 'M']");
        BinaryTreeNode<Character> root3 = constructor.buildTree(preorder3, inorder3);
        System.out.println("Constructed Tree (Level Order): " + lot.levelOrder(root3));
        System.out.println("Expected Level Order: ['J', 'K', 'L', 'M']");
        treeVisualizer.printTree(root3);
        System.out.println();
    }
}