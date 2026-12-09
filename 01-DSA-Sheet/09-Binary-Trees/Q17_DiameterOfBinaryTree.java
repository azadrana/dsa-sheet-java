/*
 * Q17. Diameter of a Binary Tree  (LeetCode 543)
 * Companies: Amazon, Microsoft, OYO Rooms
 *
 * Problem : Number of EDGES on the longest path between any two nodes.
 * Example : [1, 2, 3, 4, 5]  ->  3   (path 4-2-1-3 or 5-2-1-3)
 *
 * Approach: For each node, the longest path through it = height(left) + height(right).
 *           Compute heights bottom-up and update a global maximum in the same pass.
 * Time: O(n)   Space: O(h)
 */
public class Q17_DiameterOfBinaryTree {

    static int diameter = 0;

    static int height(Node node) {
        if (node == null) return 0;
        int left = height(node.left);
        int right = height(node.right);
        diameter = Math.max(diameter, left + right);   // path passing through this node
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        height(build(1, 2, 3, 4, 5));
        System.out.println(diameter); // 3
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
