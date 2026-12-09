import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/*
 * Q2. Reverse Level Order Traversal
 * Companies: Amazon, Microsoft, Flipkart, Adobe
 *
 * Problem : Print nodes level by level starting from the LAST level, left to right.
 * Example : [1, 2, 3, 4, 5]  ->  4 5 2 3 1
 *
 * Approach: Normal BFS (left to right), collect values, then reverse.
 *           (Trick: to keep left-to-right inside each level after reversing,
 *            push RIGHT child first, then left.)
 * Time: O(n)   Space: O(n)
 */
public class Q02_ReverseLevelOrder {

    static List<Integer> reverseLevelOrder(Node root) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            result.add(node.data);
            if (node.right != null) queue.add(node.right);   // right first
            if (node.left != null) queue.add(node.left);
        }
        Collections.reverse(result);                         // last level comes first
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverseLevelOrder(build(1, 2, 3, 4, 5))); // [4, 5, 2, 3, 1]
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
