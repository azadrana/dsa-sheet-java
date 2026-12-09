import java.util.LinkedList;
import java.util.Queue;

/*
 * Q16. Height of Binary Tree (iterative BFS version)
 * Companies: Amazon, Cadence India, CouponDunia, D-E-Shaw, FactSet, FreeCharge, MakeMyTrip
 *
 * Problem : Height = number of levels (nodes on the longest root-to-leaf path).
 * Example : [1, 2, 3, 4, null, null, null, 5]  ->  4
 *
 * Approach: (Recursive version is in Q01.) Here: BFS, count how many levels we process.
 *           Useful when the tree is very deep and recursion might overflow the stack.
 * Time: O(n)   Space: O(width)
 */
public class Q16_HeightOfBinaryTree {

    static int height(Node root) {
        if (root == null) return 0;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int levels = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {          // process one full level
                Node node = queue.poll();
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            levels++;                                 // one more level done
        }
        return levels;
    }

    public static void main(String[] args) {
        System.out.println(height(build(1, 2, 3, 4, null, null, null, 5))); // 4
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
