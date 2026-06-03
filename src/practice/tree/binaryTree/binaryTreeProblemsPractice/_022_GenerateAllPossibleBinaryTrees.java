package practice.tree.binaryTree.binaryTreeProblemsPractice;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.ArrayList;
import java.util.List;

/**
 * This class provides a method to generate all possible structurally unique binary trees
 * for a given number of nodes. The values in the nodes will range from 1 to n.
 */
public class _022_GenerateAllPossibleBinaryTrees {
    private List<BinaryTreeNode<Integer>> generateTrees(int n) {
        if(n == 0){
            return new ArrayList<>();
        }
        return generateTreesUtil(1,n);
    }

    private List<BinaryTreeNode<Integer>> generateTreesUtil(int start, int end) {
        List<BinaryTreeNode<Integer>> ans = new ArrayList<>();
        if(start > end){
            ans.add(null);
            return ans;
        }
        for(int i = start; i <=end; i++){
            List<BinaryTreeNode<Integer>> left = generateTreesUtil(start, i - 1);
            List<BinaryTreeNode<Integer>> right = generateTreesUtil(i + 1, end);
            for(BinaryTreeNode<Integer> l : left){
                for (BinaryTreeNode<Integer> r : right){
                    BinaryTreeNode<Integer> root = new BinaryTreeNode<>(i);
                    root.setLeft(l);
                    root.setRight(r);
                    ans.add(root);
                }
            }
        }
        return ans;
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