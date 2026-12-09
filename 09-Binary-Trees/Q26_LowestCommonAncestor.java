/*
 * Q26. Lowest Common Ancestor in a Binary Tree  (LeetCode 236)
 * Companies: Accolite, Amazon, American Express, Cisco, Expedia, Flipkart, MakeMyTrip, Microsoft, OYO Rooms
 *
 * Problem : Find the lowest node that has both a and b as descendants
 *           (a node is a descendant of itself).
 * Example : [3,5,1,6,2,0,8,null,null,7,4], a = 5, b = 1  ->  3
 *                                          a = 5, b = 4  ->  5
 *
 * Approach: Recursion. If the current node is a or b, return it.
 *           Search left and right. If both sides return non-null, current node is the LCA;
 *           otherwise pass up whichever side is non-null.
 * Time: O(n)   Space: O(h)
 */
public class Q26_LowestCommonAncestor {

    static Node lca(Node root, int a, int b) {
        if (root == null) return null;
        if (root.data == a || root.data == b) return root;    // found one of them
        Node left = lca(root.left, a, b);
        Node right = lca(root.right, a, b);
        if (left != null && right != null) return root;       // one on each side
        return (left != null) ? left : right;
    }

    public static void main(String[] args) {
        Node root = build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        System.out.println(lca(root, 5, 1).data); // 3
        System.out.println(lca(root, 5, 4).data); // 5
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
