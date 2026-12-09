/*
 * Q14. Same Tree  (LeetCode 100)
 * Companies: Amazon, Microsoft, Flipkart
 *
 * Problem : Check whether two trees are identical (structure and values).
 * Example : [1, 2, 3] and [1, 2, 3]  ->  true
 *
 * Approach: Recursion: both null -> true; one null or values differ -> false;
 *           otherwise compare left subtrees and right subtrees.
 * Time: O(n)   Space: O(h)
 */
public class Q14_SameTree {

    static boolean isSameTree(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.data != b.data) return false;
        return isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }

    public static void main(String[] args) {
        System.out.println(isSameTree(build(1, 2, 3), build(1, 2, 3)));         // true
        System.out.println(isSameTree(build(1, 2), build(1, null, 2)));         // false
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
