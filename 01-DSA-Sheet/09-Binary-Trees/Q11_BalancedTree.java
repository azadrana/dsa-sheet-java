/*
 * Q11. Check for Balanced Tree  (LeetCode 110)
 * Companies: Amazon, Walmart, Microsoft
 *
 * Problem : A tree is balanced if for every node, heights of left and right subtrees
 *           differ by at most 1.
 * Example : [3, 9, 20, null, null, 15, 7]  ->  true
 *           [1, 2, 2, 3, 3, null, null, 4, 4]  ->  false
 *
 * Approach: Bottom-up recursion returning height, or -1 if a subtree is unbalanced.
 *           This checks everything in ONE pass (O(n)), instead of computing heights again.
 * Time: O(n)   Space: O(h)
 */
public class Q11_BalancedTree {

    static boolean isBalanced(Node root) {
        return height(root) != -1;
    }

    static int height(Node node) {
        if (node == null) return 0;
        int left = height(node.left);
        if (left == -1) return -1;                    // left subtree unbalanced
        int right = height(node.right);
        if (right == -1) return -1;                   // right subtree unbalanced
        if (Math.abs(left - right) > 1) return -1;    // this node unbalanced
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        System.out.println(isBalanced(build(3, 9, 20, null, null, 15, 7)));       // true
        System.out.println(isBalanced(build(1, 2, 2, 3, 3, null, null, 4, 4)));   // false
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
