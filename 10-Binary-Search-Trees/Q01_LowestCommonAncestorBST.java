/*
 * Q1. Lowest Common Ancestor of a Binary Search Tree  (LeetCode 235)
 * Companies: Accolite, Amazon, Flipkart, MAQ Software, Microsoft, Samsung, Synopsys
 *
 * Problem : Find the LCA of two values in a BST.
 * Example : BST of [6,2,8,0,4,7,9,3,5], a = 2, b = 8  ->  6;   a = 2, b = 4  ->  2
 *
 * Approach: Use the BST property. If both values are smaller, LCA is in the left subtree;
 *           if both are bigger, it is in the right subtree; otherwise current node splits
 *           them -> it is the LCA.
 * Time: O(h)   Space: O(1)
 */
public class Q01_LowestCommonAncestorBST {

    static Node lca(Node root, int a, int b) {
        while (root != null) {
            if (a < root.data && b < root.data) root = root.left;        // both on left
            else if (a > root.data && b > root.data) root = root.right;  // both on right
            else return root;                                            // split point
        }
        return null;
    }

    public static void main(String[] args) {
        Node root = buildBST(6, 2, 8, 0, 4, 7, 9, 3, 5);
        System.out.println(lca(root, 2, 8).data); // 6
        System.out.println(lca(root, 2, 4).data); // 2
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
