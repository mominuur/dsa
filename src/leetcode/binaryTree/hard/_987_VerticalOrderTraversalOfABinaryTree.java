package leetcode.binaryTree.hard;

import leetcode.binaryTree.TreeNode;
import java.util.*;

/**
 * LeetCode 987: Vertical Order Traversal of a Binary Tree
 * <p>
 * Given the root of a binary tree, calculate the vertical order traversal of the binary tree.
 * For each node at position (row, col), its left and right children will be at positions (row + 1, col - 1) and (row + 1, col + 1) respectively. The root of the tree is at (0, 0).
 * The vertical order traversal of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column.
 * There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.
 * Return the vertical order traversal of the binary tree.
 * <p>
 * Link: <a href="https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/">...</a>
 */
public class _987_VerticalOrderTraversalOfABinaryTree {

    /**
     * Performs a vertical order traversal of a binary tree.
     * This method uses a depth-first search (_2_DFS) to visit every node and stores them in a TreeMap.
     * The TreeMap is structured to maintain the vertical column order first, then the horizontal row order.
     * A PriorityQueue is used for nodes in the same (row, col) position to keep them sorted by value.
     *
     * @param root The root of the binary tree.
     * @return A list of lists, where each inner list contains the node values for a vertical column.
     */
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        // TreeMap to store nodes: col -> {row -> {values}}
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        dfs(root, 0, 0, map);

        List<List<Integer>> result = new ArrayList<>();
        for (TreeMap<Integer, PriorityQueue<Integer>> cols : map.values()) {
            List<Integer> colValues = new ArrayList<>();
            for (PriorityQueue<Integer> nodes : cols.values()) {
                while (!nodes.isEmpty()) {
                    colValues.add(nodes.poll());
                }
            }
            result.add(colValues);
        }
        return result;
    }

    private void dfs(TreeNode node, int col, int row, TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map) {
        if (node == null) {
            return;
        }
        map.computeIfAbsent(col, k -> new TreeMap<>())
           .computeIfAbsent(row, k -> new PriorityQueue<>())
           .add(node.val);

        dfs(node.left, col - 1, row + 1, map);
        dfs(node.right, col + 1, row + 1, map);
    }

    /*private List<List<Integer>> verticalTraversal2(TreeNode root){
        List<List<Integer>> result = new ArrayList<>();
        TreeMap<Integer, PriorityQueue<Integer>> map = new TreeMap<>();
        dfs2(root, map, 0);
        for(PriorityQueue<Integer> nodes : map.values()){
            while(!nodes.isEmpty()){

            }
        }
    }*/



    public static void main(String[] args) {
        _987_VerticalOrderTraversalOfABinaryTree solution = new _987_VerticalOrderTraversalOfABinaryTree();

        // Test Case 1
        // Tree structure with coordinates (row, col):
        //       3 (0,0)
        //      / \
        // 9(1,-1)  20(1,1)
        //         /  \
        //    15(2,0)  7(2,2)
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);
        System.out.println("Test Case 1: " + solution.verticalTraversal(root1));
        // Expected: [[9], [3, 15], [20], [7]]

        // Test Case 2
        // Tree structure with coordinates (row, col):
        //           1 (0,0)
        //          /       \
        //     2(1,-1)       3(1,1)
        //      /   \         /   \
        // 4(2,-2) 5(2,0)   6(2,0) 7(2,2)
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.left.right = new TreeNode(5);
        root2.right.left = new TreeNode(6);
        root2.right.right = new TreeNode(7);
        System.out.println("Test Case 2: " + solution.verticalTraversal(root2));
        // Expected: [[4], [2], [1, 5, 6], [3], [7]]
    }
}
