import java.util.ArrayList;
import java.util.List;

/*
 * Q21. Boundary Traversal of Binary Tree
 * Companies: Accolite, Amazon, FactSet, Hike, Kritikal Solutions
 *
 * Problem : Print the boundary anti-clockwise: root, left boundary (no leaves),
 *           all leaves (left to right), right boundary bottom-up (no leaves).
 * Example : [1,2,3,4,5,6,7,null,null,8,9]  ->  1 2 4 8 9 6 7 3
 *
 * Approach: Three helper walks:
 *   1. Left boundary: keep going left (or right if no left), skip leaves.
 *   2. Leaves: any DFS that records leaf nodes.
 *   3. Right boundary: keep going right (or left), skip leaves, add in reverse.
 * Time: O(n)   Space: O(h)
 */
public class Q21_BoundaryTraversal {

    static boolean isLeaf(Node n) { return n.left == null && n.right == null; }

    static List<Integer> boundary(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        if (!isLeaf(root)) result.add(root.data);

        for (Node cur = root.left; cur != null; cur = (cur.left != null) ? cur.left : cur.right) {
            if (!isLeaf(cur)) result.add(cur.data);           // left boundary
        }
        addLeaves(root, result);                              // leaves

        List<Integer> right = new ArrayList<>();
        for (Node cur = root.right; cur != null; cur = (cur.right != null) ? cur.right : cur.left) {
            if (!isLeaf(cur)) right.add(cur.data);            // right boundary
        }
        for (int i = right.size() - 1; i >= 0; i--) result.add(right.get(i));   // bottom-up
        return result;
    }

    static void addLeaves(Node node, List<Integer> result) {
        if (node == null) return;
        if (isLeaf(node)) { result.add(node.data); return; }
        addLeaves(node.left, result);
        addLeaves(node.right, result);
    }

    public static void main(String[] args) {
        System.out.println(boundary(build(1, 2, 3, 4, 5, 6, 7, null, null, 8, 9))); // [1, 2, 4, 8, 9, 6, 7, 3]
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
