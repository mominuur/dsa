package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.ArrayList;
import java.util.List;

/**
 * This class provides a method to generate all possible structurally unique binary trees
 * for a given number of nodes. The values in the nodes will range from 1 to n.
 */
public class _022_GenerateAllPossibleBinaryTrees {

    /**
     * Generates all structurally unique binary trees with n nodes.
     *
     * @param n The number of nodes.
     * @return A list of the roots of all possible binary trees.
     */
    public List<BinaryTreeNode<Integer>> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        return generateTrees(1, n);
    }

    /**
     * A recursive helper method to generate trees for a given range of values.
     *
     * @param start The starting value for the nodes.
     * @param end   The ending value for the nodes.
     * @return A list of roots of the generated subtrees.
     */
    private List<BinaryTreeNode<Integer>> generateTrees(int start, int end) {
        List<BinaryTreeNode<Integer>> trees = new ArrayList<>();

        // Base case: If the range is invalid, add null to represent an empty practice.tree.
        if (start > end) {
            trees.add(null);
            return trees;
        }

        // Iterate through all numbers in the range to use each as a root.
        for (int i = start; i <= end; i++) {
            // Generate all possible left subtrees from the numbers smaller than i.
            List<BinaryTreeNode<Integer>> leftSubtrees = generateTrees(start, i - 1);

            // Generate all possible right subtrees from the numbers larger than i.
            List<BinaryTreeNode<Integer>> rightSubtrees = generateTrees(i + 1, end);

            // Combine each left subtree with each right subtree to form a new practice.tree.
            for (BinaryTreeNode<Integer> left : leftSubtrees) {
                for (BinaryTreeNode<Integer> right : rightSubtrees) {
                    BinaryTreeNode<Integer> root = new BinaryTreeNode<>(i);
                    root.setLeft(left);
                    root.setRight(right);
                    trees.add(root);
                }
            }
        }
        return trees;
    }

    public static void main(String[] args) {
        _022_GenerateAllPossibleBinaryTrees generator = new _022_GenerateAllPossibleBinaryTrees();
        int n = 3;
        List<BinaryTreeNode<Integer>> allTrees = generator.generateTrees(n);

        System.out.println("--- All Possible Binary Trees for n = " + n + " ---");
        for (int i = 0; i < allTrees.size(); i++) {
            System.out.println("--- Tree " + (i + 1) + " ---");
            TreeVisualizer.printTree(allTrees.get(i));
            System.out.println();
        }
    }
}