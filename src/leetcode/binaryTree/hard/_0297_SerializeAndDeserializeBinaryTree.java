package leetcode.binaryTree.hard;

import leetcode.binaryTree.TreeNode;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 297: Serialize and Deserialize Binary Tree
 * <p>
 * Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.
 * <p>
 * Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.
 * <p>
 * Link: <a href="https://leetcode.com/problems/serialize-and-deserialize-binary-tree/"></a>
 */
public class _0297_SerializeAndDeserializeBinaryTree {

    private static final String DELIMITER = ",";
    private static final String NULL_NODE = "N";

    // Encodes a tree to a single string using pre-order traversal.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append(NULL_NODE).append(DELIMITER);
            return;
        }
        sb.append(node.val).append(DELIMITER);
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        Queue<String> nodes = new LinkedList<>(Arrays.asList(data.split(DELIMITER)));
        return deserializeHelper(nodes);
    }

    private TreeNode deserializeHelper(Queue<String> nodes) {
        String val = nodes.poll();
        if (val == null || val.equals(NULL_NODE)) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = deserializeHelper(nodes);
        node.right = deserializeHelper(nodes);
        return node;
    }

    public static void main(String[] args) {
        _0297_SerializeAndDeserializeBinaryTree codec = new _0297_SerializeAndDeserializeBinaryTree();

        // Test Case 1
        TreeNode root1 = new TreeNode(1, new TreeNode(2), new TreeNode(3, new TreeNode(4), new TreeNode(5)));
        String serialized = codec.serialize(root1);
        System.out.println("Test Case 1 Serialized: " + serialized); // Expected: 1,2,N,N,3,4,N,N,5,N,N,
        TreeNode deserialized = codec.deserialize(serialized);
        // To verify, re-serialize the deserialized tree
        System.out.println("Test Case 1 Deserialized and Re-serialized: " + codec.serialize(deserialized));

        // Test Case 2: Empty tree
        TreeNode root2 = null;
        String serialized2 = codec.serialize(root2);
        System.out.println("Test Case 2 Serialized: " + serialized2); // Expected: N,
        TreeNode deserialized2 = codec.deserialize(serialized2);
        System.out.println("Test Case 2 Deserialized and Re-serialized: " + codec.serialize(deserialized2));
        
        // Test Case 3: More complex tree
        TreeNode root3 = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(7, new TreeNode(6), new TreeNode(9))
        );
        String serialized3 = codec.serialize(root3);
        System.out.println("Test Case 3 Serialized: " + serialized3);
        TreeNode deserialized3 = codec.deserialize(serialized3);
        System.out.println("Test Case 3 Deserialized and Re-serialized: " + codec.serialize(deserialized3));
    }
}
