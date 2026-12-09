/*
 * Q30. Binary Tree Maximum Path Sum  (LeetCode 124)
 * Companies: Samsung, Facebook
 *
 * Problem : A path is any sequence of connected nodes (no node twice). Find the maximum sum.
 * Example : [-10, 9, 20, null, null, 15, 7]  ->  42   (15 + 20 + 7)
 *
 * Approach: For each node compute the best "downward" path starting at it:
 *              gain = node + max(0, leftGain, rightGain)   (ignore negative branches)
 *           The best path THROUGH the node = node + max(0,leftGain) + max(0,rightGain).
 *           Update a global maximum with it.
 * Time: O(n)   Space: O(h)
 */
public class Q30_BinaryTreeMaxPathSum {

    static int best = Integer.MIN_VALUE;

    static int gain(Node node) {
        if (node == null) return 0;
        int left = Math.max(0, gain(node.left));     // drop negative branches
        int right = Math.max(0, gain(node.right));
        best = Math.max(best, node.data + left + right);   // path bending at this node
        return node.data + Math.max(left, right);    // can extend only one side upwards
    }

    public static void main(String[] args) {
        gain(build(-10, 9, 20, null, null, 15, 7));
        System.out.println(best); // 42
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
