import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q20. Diagonal Traversal of Binary Tree
 * Companies: Amazon, Microsoft
 *
 * Problem : Print nodes diagonal by diagonal (lines of slope -1). Going RIGHT stays on the
 *           same diagonal; going LEFT moves to the next diagonal.
 * Example : [8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13]  ->  8 10 14 3 6 7 13 1 4
 *
 * Approach: Queue. For each node taken from the queue, walk along its right chain
 *           (same diagonal), printing nodes and adding every left child to the queue
 *           (they start the next diagonal).
 * Time: O(n)   Space: O(n)
 */
public class Q20_DiagonalTraversal {

    static List<Integer> diagonal(Node root) {
        List<Integer> result = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            while (current != null) {                         // walk the diagonal
                result.add(current.data);
                if (current.left != null) queue.add(current.left);   // next diagonal
                current = current.right;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Node root = build(8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13);
        System.out.println(diagonal(root)); // [8, 10, 14, 3, 6, 7, 13, 1, 4]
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
