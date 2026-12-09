/*
 * Q12. Transform to Sum Tree
 * Companies: Amazon, FactSet, Microsoft, Samsung, Walmart
 *
 * Problem : Replace every node's value with the sum of its left and right subtrees
 *           (original values). Leaves become 0.
 * Example : [10, -2, 6, 8, -4, 7, 5]  ->  [20, 4, 12, 0, 0, 0, 0]
 *
 * Approach: Post-order recursion that returns the ORIGINAL sum of the subtree
 *           (old value + new value of the node).
 * Time: O(n)   Space: O(h)
 */
public class Q12_TransformToSumTree {

    static int toSumTree(Node node) {
        if (node == null) return 0;
        int oldValue = node.data;
        int leftSum = toSumTree(node.left);     // original sum of left subtree
        int rightSum = toSumTree(node.right);   // original sum of right subtree
        node.data = leftSum + rightSum;         // new value
        return node.data + oldValue;            // original sum of this whole subtree
    }

    static void levelPrint(Node root) {
        StringBuilder sb = new StringBuilder();
        java.util.Queue<Node> q = new java.util.LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            sb.append(n.data).append(" ");
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        Node root = build(10, -2, 6, 8, -4, 7, 5);
        toSumTree(root);
        levelPrint(root); // 20 4 12 0 0 0 0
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
