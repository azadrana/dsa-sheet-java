import java.util.HashSet;

/*
 * Q24. Check if a Binary Tree has a Duplicate Subtree of Size 2 or More
 * Companies: Google
 *
 * Problem : Return true if two identical subtrees (each with at least 2 nodes) exist.
 * Example :        1
 *                /   \
 *               2     3
 *              / \     \
 *             4   5     2
 *                      / \
 *                     4   5        ->  true  (subtree 2-4-5 appears twice)
 *
 * Approach: Serialize every subtree as a string (post-order: "left,right,value").
 *           Store serializations of non-leaf subtrees in a HashSet; a repeat = duplicate.
 * Time: O(n^2) worst (string building)   Space: O(n^2)
 */
public class Q24_DuplicateSubtreeExists {

    static HashSet<String> seen = new HashSet<>();
    static boolean found = false;

    static String serialize(Node node) {
        if (node == null) return "#";
        String key = serialize(node.left) + "," + serialize(node.right) + "," + node.data;
        boolean isLeaf = node.left == null && node.right == null;
        if (!isLeaf) {                               // only subtrees with size >= 2
            if (seen.contains(key)) found = true;    // seen before -> duplicate
            seen.add(key);
        }
        return key;
    }

    public static void main(String[] args) {
        serialize(build(1, 2, 3, 4, 5, null, 2, null, null, null, null, 4, 5));
        System.out.println(found); // true
    }

    // ---------- helpers: Node + build tree from level order (null = no child) ----------
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node build(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;
        Node root = new Node(values[0]);
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < values.length) {
            Node current = queue.poll();
            if (values[i] != null) { current.left = new Node(values[i]); queue.add(current.left); }
            i++;
            if (i < values.length && values[i] != null) { current.right = new Node(values[i]); queue.add(current.right); }
            i++;
        }
        return root;
    }
}
