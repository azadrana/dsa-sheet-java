import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

/*
 * Q18. Top View of Binary Tree
 * Companies: Microsoft, Adobe, Expedia Group
 *
 * Problem : Nodes visible when looking from above, from leftmost to rightmost column.
 * Example : [1, 2, 3, 4, 5, 6, 7]  ->  [4, 2, 1, 3, 7]
 *
 * Approach: BFS with horizontal distance (hd): root 0, left child hd-1, right child hd+1.
 *           The FIRST node seen at each hd (BFS = top-most) is in the top view.
 *           TreeMap keeps columns sorted.
 * Time: O(n log n)   Space: O(n)
 */
public class Q18_TopView {

    static class Pair {
        Node node;
        int hd;
        Pair(Node node, int hd) { this.node = node; this.hd = hd; }
    }

    static TreeMap<Integer, Integer> topView(Node root) {
        TreeMap<Integer, Integer> columnTop = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0));
        while (!queue.isEmpty()) {
            Pair p = queue.poll();
            columnTop.putIfAbsent(p.hd, p.node.data);            // only the first one
            if (p.node.left != null) queue.add(new Pair(p.node.left, p.hd - 1));
            if (p.node.right != null) queue.add(new Pair(p.node.right, p.hd + 1));
        }
        return columnTop;
    }

    public static void main(String[] args) {
        System.out.println(topView(build(1, 2, 3, 4, 5, 6, 7)).values()); // [4, 2, 1, 3, 7]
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
