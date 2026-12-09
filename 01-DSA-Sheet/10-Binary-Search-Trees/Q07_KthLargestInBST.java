/*
 * Q7. Kth Largest Element in BST
 * Companies: Accolite, Amazon, Samsung, SAP Labs, Microsoft
 *
 * Problem : Find the kth largest value.
 * Example : BST of [4, 2, 9], k = 2  ->  4
 *
 * Approach: REVERSE inorder (right, node, left) visits values from largest to smallest.
 *           Count nodes; the kth visited is the answer.
 * Time: O(h + k)   Space: O(h)
 */
public class Q07_KthLargestInBST {

    static int count = 0, answer = -1;

    static void reverseInorder(Node node, int k) {
        if (node == null || count >= k) return;
        reverseInorder(node.right, k);         // bigger values first
        count++;
        if (count == k) { answer = node.data; return; }
        reverseInorder(node.left, k);
    }

    public static void main(String[] args) {
        reverseInorder(buildBST(4, 2, 9), 2);
        System.out.println(answer); // 4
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
