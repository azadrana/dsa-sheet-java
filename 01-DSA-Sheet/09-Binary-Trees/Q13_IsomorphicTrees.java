/*
 * Q13. Check if Tree is Isomorphic
 * Companies: Amazon, Microsoft
 *
 * Problem : Two trees are isomorphic if one can become the other by swapping the left and
 *           right children of some nodes.
 * Example : [1,2,3,4,5,6,null,null,null,7,8] and [1,3,2,null,6,4,5,null,null,null,null,8,7]  ->  true
 *
 * Approach: Recursion. Roots must match, and either
 *           (left~left AND right~right)  or  (left~right AND right~left).
 * Time: O(n)   Space: O(h)
 */
public class Q13_IsomorphicTrees {

    static boolean isIsomorphic(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.data != b.data) return false;
        boolean noSwap = isIsomorphic(a.left, b.left) && isIsomorphic(a.right, b.right);
        boolean swap = isIsomorphic(a.left, b.right) && isIsomorphic(a.right, b.left);
        return noSwap || swap;
    }

    public static void main(String[] args) {
        Node a = build(1, 2, 3, 4, 5, 6, null, null, null, 7, 8);
        Node b = build(1, 3, 2, null, 6, 4, 5, null, null, null, null, 8, 7);
        System.out.println(isIsomorphic(a, b));                       // true
        System.out.println(isIsomorphic(build(1, 2), build(1, 3)));   // false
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
