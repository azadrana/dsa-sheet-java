/*
 * Q1. Maximum Depth of Binary Tree  (LeetCode 104)
 * Companies: Amazon, Cadence India, CouponDunia, D-E-Shaw, FactSet, FreeCharge, MakeMyTrip
 *
 * Problem : Number of nodes on the longest path from root to a leaf.
 * Example : [3, 9, 20, null, null, 15, 7]  ->  3
 *
 * Approach: Recursion: depth = 1 + max(depth of left, depth of right). Empty tree = 0.
 * Time: O(n)   Space: O(h)  h = height
 */
public class Q01_MaxDepth {

    static int maxDepth(Node root) {
        if (root == null) return 0;                                  // empty tree
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        System.out.println(maxDepth(build(3, 9, 20, null, null, 15, 7))); // 3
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
