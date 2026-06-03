package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.HashMap;
import java.util.Map;

/**
 * This class provides a method to construct a binary practice.tree from its postorder and inorder traversals.
 */
public class _017_ConstructTreeFromInorderAndPostorder {

    private BinaryTreeNode<Integer> buildTree(Integer[] inorder, Integer[] postorder) {
        if (inorder == null || postorder == null || inorder.length != postorder.length) {
            return null;
        }
        Map<Integer, Integer> indexMap = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            indexMap.put(inorder[i], i);
        }
        int[] postIndex = {postorder.length - 1};
        return buildTreeUtil(postorder, indexMap, postIndex, 0, inorder.length - 1);
    }

    private BinaryTreeNode<Integer> buildTreeUtil(Integer[] postorder, Map<Integer, Integer> indexMap, int[] postIndex, int start, int end) {
        if(start > end){
            return null;
        }
        Integer rootValue = postorder[postIndex[0]--];
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(rootValue);

        Integer inOrderInd = indexMap.get(rootValue);

        // We build the right subtree first because we are traversing the postorder array from the end.
        // The element before the current root in postorder is the root of the right subtree.
        root.setRight(buildTreeUtil(postorder,indexMap,postIndex,inOrderInd + 1, end));
        root.setLeft(buildTreeUtil(postorder,indexMap,postIndex,start,inOrderInd -1));
        return root;
    }

    public static void main(String[] args) {
        _017_ConstructTreeFromInorderAndPostorder constructor = new _017_ConstructTreeFromInorderAndPostorder();

        // --- Test Case 1: General Tree ---
        /*
         * Corresponding Tree:
         *         3
         *        / \
         *       9  20
         *         /  \
         *        15   7
         */
        System.out.println("--- Test Case 1: General Tree ---");
        Integer[] inorder = {9, 3, 15, 20, 7};
        Integer[] postorder = {9, 15, 7, 20, 3};
        BinaryTreeNode<Integer> root1 = constructor.buildTree(inorder, postorder); // Now works with the generic method
        TreeVisualizer.printTree(root1);
        System.out.println();

        // --- Test Case 2: Left-skewed practice.tree ---
        /*
         * Corresponding Tree:
         *         1
         *        /
         *       2
         *      /
         *     3
         *    /
         *   4
         */
        System.out.println("--- Test Case 2: Left-Skewed Tree ---");
        Integer[] inorder2 = {4, 3, 2, 1};
        Integer[] postorder2 = {4, 3, 2, 1};
        BinaryTreeNode<Integer> root2 = constructor.buildTree(inorder2, postorder2);
        TreeVisualizer.printTree(root2);
        System.out.println();

        // --- Test Case 3: Right-skewed practice.tree ---
        /*
         * Corresponding Tree:
         *         1
         *          \
         *           2
         *            \
         *             3
         *              \
         *               4
         */
        System.out.println("--- Test Case 3: Right-Skewed Tree ---");
        Integer[] inorder3 = {1, 2, 3, 4};
        Integer[] postorder3 = {4, 3, 2, 1};
        BinaryTreeNode<Integer> root3 = constructor.buildTree(inorder3, postorder3);
        TreeVisualizer.printTree(root3);
        System.out.println();
    }
}