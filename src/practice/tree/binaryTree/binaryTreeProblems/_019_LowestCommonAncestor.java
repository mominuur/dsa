package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

/**
 * This class provides a method to find the Lowest Common Ancestor (LCA) of two nodes in a binary practice.tree.
 * The Lowest Common Ancestor is defined as the lowest node in the tree that has both node1 and node2 as descendants.
 * In other words, it's the shared ancestor of node1 and node2 that is located farthest from the root.
 */
import java.util.ArrayList;
import java.util.List;
public class _019_LowestCommonAncestor {

    /**
     * Finds the Lowest Common Ancestor (LCA) of two nodes in a binary practice.tree.
     *
     * This method uses a recursive approach to find the LCA. The algorithm works as follows:
     * 1. Start traversing the tree from the root.
     * 2. If the current node is null, we've reached the end of a path, so we return null.
     * 3. If the current node's data matches either of the two target nodes (node1 or node2),
     *    then the current node is a potential LCA. We return the current node. This is because
     *    if the other node is in its subtree, this node is the LCA. If not, the other node's
     *    ancestor will be the LCA.
     * 4. If the current node is not one of the target nodes, we recursively call the function
     *    for the left and right subtrees.
     * 5. After the recursive calls return, we check the results:
     *    - If both the left and right recursive calls return non-null values, it means that
     *      node1 was found in one subtree and node2 in the other. Therefore, the current
     *      node is their Lowest Common Ancestor.
     *    - If only one of the recursive calls returns a non-null value (either left or right),
     *      it means that both target nodes are in that subtree. In this case, the returned
     *      node from that call is the LCA, so we propagate it up the call stack.
     *    - If both calls return null, neither node was found in the current subtree.
     *
     * @param root  The root of the binary tree.
     * @param node1 The first node.
     * @param node2 The second node.
     * @param <T>   The type of data in the tree nodes.
     * @return The LCA of node1 and node2, or null if not found.
     */
    public <T> BinaryTreeNode<T> findLCA(BinaryTreeNode<T> root, BinaryTreeNode<T> node1, BinaryTreeNode<T> node2) {
        // Base case: If the tree is empty, return null.
        if (root == null) {
            return null;
        }

        // If the current node is one of the target nodes, it is a potential LCA.
        // This is because a node can be a descendant of itself.
        //1. Did I find a target -> Return Myself
        if (root.getData().equals(node1.getData()) || root.getData().equals(node2.getData())) {
            return root;
        }

        // Recursively search for the nodes in the left and right subtrees.
        BinaryTreeNode<T> leftLCA = findLCA(root.getLeft(), node1, node2);
        BinaryTreeNode<T> rightLCA = findLCA(root.getRight(), node1, node2);

        // If both recursive calls return a non-null node, it means one node was found
        // in the left subtree and the other in the right subtree. Thus, the current node
        // is their Lowest Common Ancestor.
        //2. Did I get returns from both left and right? -> I am the LCA return myself
        if (leftLCA != null && rightLCA != null) {
            return root;
        }

        // Otherwise, if only one of the nodes was found, it means both nodes are in that
        // subtree. The non-null value returned (leftLCA or rightLCA) is the actual LCA.
        // We propagate that node up the call stack. If both are null, we return null.
        // 3. Did I get a return from just one side? -> pass that return up
        return (leftLCA != null) ? leftLCA : rightLCA;
    }

    /**
     * Finds the LCA by first finding the paths from the root to each node.
     * This approach simulates "climbing up" from the nodes by traversing their stored paths.
     *
     * 1. Find the path from the root to node1 and store it.
     * 2. Find the path from the root to node2 and store it.
     * 3. Iterate through both paths simultaneously until they diverge.
     * 4. The last common node before the divergence is the LCA.
     *
     * @param root  The root of the binary practice.tree.
     * @param node1 The first node.
     * @param node2 The second node.
     * @param <T>   The type of data in the tree nodes.
     * @return The LCA of node1 and node2, or null if not found.
     */
    public <T> BinaryTreeNode<T> findLCAByPath(BinaryTreeNode<T> root, BinaryTreeNode<T> node1, BinaryTreeNode<T> node2) {
        List<BinaryTreeNode<T>> path1 = new ArrayList<>();
        List<BinaryTreeNode<T>> path2 = new ArrayList<>();

        // Find paths from root to node1 and node2. If either path is not found, no LCA exists.
        if (!findPath(root, node1, path1) || !findPath(root, node2, path2)) {
            return null;
        }

        BinaryTreeNode<T> lca = null;
        // Iterate through both paths to find the last common node.
        for (int i = 0; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i).getData().equals(path2.get(i).getData())) {
                lca = path1.get(i);
            } else {
                // Paths have diverged, the previous node was the LCA.
                break;
            }
        }
        return lca;
    }

    /**
     * A helper method to find the path from a root to a target node.
     * It performs a recursive _2_DFS and stores the path in a list.
     *
     * @return true if a path is found, false otherwise.
     */
    private <T> boolean findPath(BinaryTreeNode<T> root, BinaryTreeNode<T> target, List<BinaryTreeNode<T>> path) {
        if (root == null) {
            return false;
        }

        // Add the current node to the path.
        path.add(root);

        // If the current node is the target, we've found the path.
        if (root.getData().equals(target.getData())) {
            return true;
        }

        // Recursively search in the left and right subtrees.
        if (findPath(root.getLeft(), target, path) || findPath(root.getRight(), target, path)) {
            return true;
        }

        // If the target is not in this subtree, remove the current node from the path (backtrack).
        path.removeLast();
        return false;
    }

    public static void main(String[] args) {
        _019_LowestCommonAncestor lcaFinder = new _019_LowestCommonAncestor();

        /*
         * Construct the following binary practice.tree:
         *
         *         1
         *        / \
         *       2   3
         *      / \   \
         *     4   5   6
         *        /
         *       7
         */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
        BinaryTreeNode<Integer> node2 = new BinaryTreeNode<>(2);
        BinaryTreeNode<Integer> node3 = new BinaryTreeNode<>(3);
        BinaryTreeNode<Integer> node4 = new BinaryTreeNode<>(4);
        BinaryTreeNode<Integer> node5 = new BinaryTreeNode<>(5);
        BinaryTreeNode<Integer> node6 = new BinaryTreeNode<>(6);
        BinaryTreeNode<Integer> node7 = new BinaryTreeNode<>(7);

        root.setLeft(node2);
        root.setRight(node3);
        node2.setLeft(node4);
        node2.setRight(node5);
        node3.setRight(node6);
        node5.setLeft(node7);

        System.out.println("--- Tree Structure ---");
        TreeVisualizer.printTree(root);
        System.out.println();

        // --- Test Case 1: LCA of 4 and 5 ---
        System.out.println("--- Test Case 1: LCA of 4 and 5 ---");
        BinaryTreeNode<Integer> lca1 = lcaFinder.findLCA(root, node4, node5);
        System.out.println("LCA: " + (lca1 != null ? lca1.getData() : "Not found")); // Expected: 2
        System.out.println();

        // --- Test Case 2: LCA of 4 and 7 ---
        System.out.println("--- Test Case 2: LCA of 4 and 7 ---");
        BinaryTreeNode<Integer> lca2 = lcaFinder.findLCA(root, node4, node7);
        System.out.println("LCA: " + (lca2 != null ? lca2.getData() : "Not found")); // Expected: 2
        System.out.println();

        // --- Test Case 3: LCA of 2 and 3 ---
        System.out.println("--- Test Case 3: LCA of 2 and 3 ---");
        BinaryTreeNode<Integer> lca3 = lcaFinder.findLCA(root, node2, node3);
        System.out.println("LCA: " + (lca3 != null ? lca3.getData() : "Not found")); // Expected: 1
        System.out.println();

        // --- Test Case 4: One node is the ancestor of the other ---
        System.out.println("--- Test Case 4: LCA of 2 and 7 ---");
        BinaryTreeNode<Integer> lca4 = lcaFinder.findLCA(root, node2, node7);
        System.out.println("LCA: " + (lca4 != null ? lca4.getData() : "Not found")); // Expected: 2
        System.out.println();

        // --- Test Case 5: Nodes not in the practice.tree ---
        System.out.println("--- Test Case 5: LCA of 8 and 9 ---");
        BinaryTreeNode<Integer> node8 = new BinaryTreeNode<>(8);
        BinaryTreeNode<Integer> node9 = new BinaryTreeNode<>(9);
        BinaryTreeNode<Integer> lca5 = lcaFinder.findLCA(root, node8, node9);
        System.out.println("LCA: " + (lca5 != null ? lca5.getData() : "Not found")); // Expected: Not found
        System.out.println();

        // --- Test Case 6: Using the path-based method for 4 and 7 ---
        System.out.println("--- Test Case 6: LCA of 4 and 7 (Path-based) ---");
        BinaryTreeNode<Integer> lca6 = lcaFinder.findLCAByPath(root, node4, node7);
        System.out.println("LCA: " + (lca6 != null ? lca6.getData() : "Not found")); // Expected: 2
        System.out.println();
    }
}