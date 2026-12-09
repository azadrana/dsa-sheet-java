import java.util.ArrayList;
import java.util.List;

/*
 * Q6. Left View of Binary Tree
 * Companies: Microsoft, Adobe, Cisco
 *
 * Problem : Nodes visible when the tree is seen from the left side (first node of each level).
 * Example : [1, 2, 3, 4, 5, 6, 7, null, 8]  ->  [1, 2, 4, 8]
 *
 * Approach: DFS visiting LEFT child first, carrying the level.
 *           The first time we reach a new level, that node is visible.
 * Time: O(n)   Space: O(h)
 */
public class Q06_LeftView {

    static void leftView(Node node, int level, List<Integer> result) {
        if (node == null) return;
        if (level == result.size()) result.add(node.data);   // first node of this level
        leftView(node.left, level + 1, result);              // left first
        leftView(node.right, level + 1, result);
    }

    public static void main(String[] args) {
        List<Integer> result = new ArrayList<>();
        leftView(build(1, 2, 3, 4, 5, 6, 7, null, 8), 0, result);
        System.out.println(result); // [1, 2, 4, 8]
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
