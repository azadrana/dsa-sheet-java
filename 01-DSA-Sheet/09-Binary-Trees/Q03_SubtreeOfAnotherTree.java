/*
 * Q3. Subtree of Another Tree  (LeetCode 572)
 * Companies: Amazon, Microsoft, Facebook
 *
 * Problem : Is 'sub' exactly equal to some subtree of 'root'?
 * Example : root = [3,4,5,1,2], sub = [4,1,2]  ->  true
 *
 * Approach: For every node of root, check if the tree starting there is the same as sub.
 * Time: O(n * m)   Space: O(h)
 */
public class Q03_SubtreeOfAnotherTree {

    static boolean isSubtree(Node root, Node sub) {
        if (root == null) return false;
        if (isSame(root, sub)) return true;                       // matches here
        return isSubtree(root.left, sub) || isSubtree(root.right, sub);  // try children
    }

    static boolean isSame(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.data != b.data) return false;
        return isSame(a.left, b.left) && isSame(a.right, b.right);
    }

    public static void main(String[] args) {
        System.out.println(isSubtree(build(3, 4, 5, 1, 2), build(4, 1, 2)));                      // true
        System.out.println(isSubtree(build(3, 4, 5, 1, 2, null, null, null, null, 0), build(4, 1, 2))); // false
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
