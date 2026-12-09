import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q8. ZigZag Tree Traversal  (LeetCode 103)
 * Companies: Amazon, Cisco, FactSet, Hike, Snapdeal, Walmart, Microsoft, Flipkart
 *
 * Problem : Level order, but alternate direction: left->right, then right->left, ...
 * Example : [1, 2, 3, 4, 5, 6, 7]  ->  [1, 3, 2, 4, 5, 6, 7]
 *
 * Approach: Normal BFS by levels. For odd levels, add values at the FRONT of the level list.
 * Time: O(n)   Space: O(n)
 */
public class Q08_ZigZagTraversal {

    static List<Integer> zigZag(Node root) {
        List<Integer> result = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList<Integer> level = new LinkedList<>();
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                if (leftToRight) level.addLast(node.data);   // normal order
                else level.addFirst(node.data);              // reversed order
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.addAll(level);
            leftToRight = !leftToRight;                      // flip direction
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(zigZag(build(1, 2, 3, 4, 5, 6, 7))); // [1, 3, 2, 4, 5, 6, 7]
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
