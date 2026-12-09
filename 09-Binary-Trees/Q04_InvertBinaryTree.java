/*
 * Q4. Invert Binary Tree  (LeetCode 226)
 * Companies: Amazon, Hike
 *
 * Problem : Swap left and right children of every node (in place).
 * Example : [4,2,7,1,3,6,9]  ->  [4,7,2,9,6,3,1]
 *
 * Approach: Recursion: swap the children of the root, then invert both subtrees.
 * Time: O(n)   Space: O(h)
 */
public class Q04_InvertBinaryTree {

    static Node invert(Node root) {
        if (root == null) return null;
        Node temp = root.left;          // swap children
        root.left = root.right;
        root.right = temp;
        invert(root.left);              // invert subtrees
        invert(root.right);
        return root;
    }

    static void levelPrint(Node root) {
        StringBuilder sb = new StringBuilder();
        java.util.Queue<Node> q = new java.util.LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            sb.append(n.data).append(" ");
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        levelPrint(invert(build(4, 2, 7, 1, 3, 6, 9))); // 4 7 2 9 6 3 1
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
