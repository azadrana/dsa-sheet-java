/*
 * Q13. Count BST Nodes that Lie in a Given Range
 * Companies: D-E-Shaw, Google
 *
 * Problem : Count nodes with values in [low, high].
 * Example : BST of [10, 5, 50, 1, 40, 100], range [5, 45]  ->  3   (5, 10, 40)
 *
 * Approach: Recursion with pruning:
 *   value < low  -> only the right subtree can have answers
 *   value > high -> only the left subtree
 *   otherwise    -> count 1 + both subtrees
 * Time: O(h + k)  k = nodes in range   Space: O(h)
 */
public class Q13_CountNodesInRange {

    static int countInRange(Node node, int low, int high) {
        if (node == null) return 0;
        if (node.data < low) return countInRange(node.right, low, high);   // too small
        if (node.data > high) return countInRange(node.left, low, high);   // too big
        return 1 + countInRange(node.left, low, high) + countInRange(node.right, low, high);
    }

    public static void main(String[] args) {
        System.out.println(countInRange(buildBST(10, 5, 50, 1, 40, 100), 5, 45)); // 3
    }

    // ---------- helpers: Node + build a BST by inserting values one by one ----------
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) root.left = insert(root.left, value);
        else root.right = insert(root.right, value);
        return root;
    }

    static Node buildBST(int... values) {
        Node root = null;
        for (int v : values) root = insert(root, v);
        return root;
    }

    static void inorderPrint(Node root) {
        StringBuilder sb = new StringBuilder();
        inorderCollect(root, sb);
        System.out.println(sb.toString().trim());
    }

    static void inorderCollect(Node node, StringBuilder sb) {
        if (node == null) return;
        inorderCollect(node.left, sb);
        sb.append(node.data).append(" ");
        inorderCollect(node.right, sb);
    }
}
