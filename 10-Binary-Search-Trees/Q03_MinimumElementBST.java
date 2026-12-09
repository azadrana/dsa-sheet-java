/*
 * Q3. Minimum Element in BST
 * Companies: Microsoft
 *
 * Problem : Find the smallest value in a BST.
 * Example : BST of [5, 4, 6, 3, 7, 1]  ->  1
 *
 * Approach: The smallest value is the leftmost node. Keep going left.
 * Time: O(h)   Space: O(1)
 */
public class Q03_MinimumElementBST {

    static int minValue(Node root) {
        if (root == null) return -1;
        while (root.left != null) root = root.left;   // leftmost node
        return root.data;
    }

    public static void main(String[] args) {
        System.out.println(minValue(buildBST(5, 4, 6, 3, 7, 1))); // 1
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
