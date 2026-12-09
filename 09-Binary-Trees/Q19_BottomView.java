import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

/*
 * Q19. Bottom View of Binary Tree
 * Companies: DE Shaw India
 *
 * Problem : Nodes visible from below, left to right. If two nodes share a column and level,
 *           take the later one in level order.
 * Example : [20, 8, 22, 5, 3, null, 25, null, null, 10, 14]  ->  [5, 10, 3, 14, 25]
 *
 * Approach: BFS with horizontal distance. Keep OVERWRITING the value for each hd —
 *           the last node seen at a column is the bottom-most.
 * Time: O(n log n)   Space: O(n)
 */
public class Q19_BottomView {

    static class Pair {
        Node node;
        int hd;
        Pair(Node node, int hd) { this.node = node; this.hd = hd; }
    }

    static TreeMap<Integer, Integer> bottomView(Node root) {
        TreeMap<Integer, Integer> columnBottom = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0));
        while (!queue.isEmpty()) {
            Pair p = queue.poll();
            columnBottom.put(p.hd, p.node.data);                 // overwrite -> last wins
            if (p.node.left != null) queue.add(new Pair(p.node.left, p.hd - 1));
            if (p.node.right != null) queue.add(new Pair(p.node.right, p.hd + 1));
        }
        return columnBottom;
    }

    public static void main(String[] args) {
        Node root = build(20, 8, 22, 5, 3, null, 25, null, null, 10, 14);
        System.out.println(bottomView(root).values()); // [5, 10, 3, 14, 25]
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
