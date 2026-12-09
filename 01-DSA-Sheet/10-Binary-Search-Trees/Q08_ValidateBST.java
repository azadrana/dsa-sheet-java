/*
 * Q8. Validate Binary Search Tree  (LeetCode 98)
 * Companies: OYO Rooms, Qualcomm, Samsung, Snapdeal, VMWare, Walmart, Amazon, Facebook
 *
 * Problem : Check if a binary tree is a valid BST (left < node < right for ALL descendants).
 * Example : 2(1, 3) -> true,   5(1, 4(3, 6)) -> false
 *
 * Approach: Pass a valid range (min, max) down. Each node must lie strictly inside its range.
 *           Use long so Integer.MIN/MAX values work.
 * Time: O(n)   Space: O(h)
 */
public class Q08_ValidateBST {

    static boolean isValid(Node node, long min, long max) {
        if (node == null) return true;
        if (node.data <= min || node.data >= max) return false;    // out of range
        return isValid(node.left, min, node.data)                  // left must be smaller
            && isValid(node.right, node.data, max);                // right must be bigger
    }

    public static void main(String[] args) {
        Node good = new Node(2);
        good.left = new Node(1);
        good.right = new Node(3);
        System.out.println(isValid(good, Long.MIN_VALUE, Long.MAX_VALUE)); // true

        Node bad = new Node(5);
        bad.left = new Node(1);
        bad.right = new Node(4);
        bad.right.left = new Node(3);
        bad.right.right = new Node(6);
        System.out.println(isValid(bad, Long.MIN_VALUE, Long.MAX_VALUE));  // false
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
