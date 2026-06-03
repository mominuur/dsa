package practice.tree.binaryTree.binaryTreeProblems;

import practice.tree.binaryTree.BinaryTreeNode;
import practice.tree.visualizer.TreeVisualizer;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * This class provides a method to perform a zigzag (or spiral) traversal of a binary practice.tree.
 * In a zigzag traversal, nodes are visited level by level, alternating between left-to-right
 * and right-to-left order.
 */
public class _020_ZigZagTraversal {

    /**
     * Performs a zigzag traversal of a binary practice.tree using a single queue and a LinkedList.
     *
     * This implementation uses a single queue for a standard level-order traversal. A boolean
     * flag, `leftToRight`, determines the order of insertion into the list for the current level.
     *
     * 1. The root is initially added to the queue.
     * 2. The algorithm iterates as long as the queue is not empty.
     * 3. In each iteration, we process one level. We find the number of nodes at the current
     *    level by getting the queue's size.
     * 4. We create a `LinkedList` (`currentLevelNodes`) to store the values of the nodes at this level.
     *    Using a `LinkedList` allows for efficient insertion at both the beginning and the end.
     * 5. We loop for the number of nodes at this level, dequeue each node, and enqueue its children.
     * 6. Based on the `leftToRight` flag, we add the node's value to our `LinkedList`:
     *    - If `leftToRight` is true, we add the element to the end of the list (`addLast`).
     *    - If `leftToRight` is false, we add the element to the beginning of the list (`addFirst`),
     *      which effectively reverses the order for that level without a separate `reverse` call.
     * 7. After processing all nodes for the level, we add all elements from the `LinkedList` to our
     *    final result list.
     * 8. We then flip the `leftToRight` flag for the next level.
     *
     * @param root The root of the binary practice.tree.
     * @param <T>  The type of data in the practice.tree nodes.
     * @return A list containing the node values in zigzag order.
     */
    public <T> List<List<T>> zigzagLevelOrder(BinaryTreeNode<T> root) {
        List<List<T>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<BinaryTreeNode<T>> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            LinkedList<T> currentLevelNodes = new LinkedList<>();

            for (int i = 0; i < levelSize; i++) {
                BinaryTreeNode<T> node = queue.poll();

                if (leftToRight) {
                    currentLevelNodes.addLast(node.getData());
                } else {
                    currentLevelNodes.addFirst(node.getData());
                }

                if (node.getLeft() != null) {
                    queue.offer(node.getLeft());
                }
                if (node.getRight() != null) {
                    queue.offer(node.getRight());
                }
            }
            result.add(currentLevelNodes);
            leftToRight = !leftToRight; // Flip the direction for the next level
        }
        return result;
    }

    public static void main(String[] args) {
        _020_ZigZagTraversal zigzagTraversal = new _020_ZigZagTraversal();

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
        root.setLeft(new BinaryTreeNode<>(2));
        root.setRight(new BinaryTreeNode<>(3));
        root.getLeft().setLeft(new BinaryTreeNode<>(4));
        root.getLeft().setRight(new BinaryTreeNode<>(5));
        root.getRight().setRight(new BinaryTreeNode<>(6));
        root.getLeft().getRight().setLeft(new BinaryTreeNode<>(7));

        System.out.println("--- Tree Structure ---");
        TreeVisualizer.printTree(root);
        System.out.println();

        // --- Test Case: Zigzag traversal ---
        System.out.println("--- Test Case: Zigzag Traversal ---");
        List<List<Integer>> zigzagOrder = zigzagTraversal.zigzagLevelOrder(root);
        System.out.println("Zigzag Order: " + zigzagOrder); // Expected: [[1], [3, 2], [4, 5, 6], [7]]
        System.out.println();
    }
}

/*
 * --- Complexity Analysis of Zigzag Traversal Methods ---
 *
 * Let N be the number of nodes in the binary practice.tree and W be the maximum width of the practice.tree.
 *
 * 1. Two-Stack Method:
 *    - Time Complexity: O(N)
 *      Each node is pushed and popped from the stacks exactly once.
 *    - Space Complexity: O(W)
 *      In the worst case, the two stacks together will hold all the nodes of the widest level
 *      of the practice.tree. For a complete binary practice.tree, the last level can contain up to N/2 nodes,
 *      so the space complexity is O(N) in that case.
 *
 * 2. Single-Queue with `Collections.reverse()` Method:
 *    - Time Complexity: O(N)
 *      Each node is enqueued and dequeued once. However, for every other level, we call
 *      `Collections.reverse()`, which takes time proportional to the number of nodes in that level.
 *      Since the sum of nodes in all levels is N, the total time for reversals is also O(N).
 *      Thus, the overall time complexity remains O(N).
 *    - Space Complexity: O(W)
 *      The space is dominated by the queue, which holds at most one level of nodes (the widest).
 *      The temporary list for the current level also contributes, but it's of the same order.
 *      So, the space complexity is O(W), which can be O(N) for a complete binary practice.tree.
 *
 * 3. Single-Queue with `LinkedList.addFirst()` Method (Current Implementation):
 *    - Time Complexity: O(N)
 *      Each node is enqueued and dequeued once. The `addFirst()` and `addLast()` operations on a
 *      `LinkedList` are O(1). Therefore, this is the most efficient method in terms of constant
 *      factors, as it avoids the overhead of reversing a list.
 *    - Space Complexity: O(W)
 *      Similar to the other methods, the space is determined by the maximum number of nodes at
 *      any single level, which is stored in the queue. So, the space complexity is O(W), which
 *      can be O(N) for a complete binary practice.tree.
 *
 * --- Conclusion ---
 * All three methods have the same asymptotic time and space complexity. However, the third method
 * (single queue with `LinkedList`) is generally the most performant in practice because it avoids
*  the overhead of list reversal, making its constant factor smaller. It's also often considered
 * more elegant and concise.
 */