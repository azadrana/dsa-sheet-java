/*
 * Q5. Check whether BST Contains a Dead End
 * Companies: Walmart
 *
 * Problem : (Only positive integers.) A dead end is a leaf where we can't insert any
 *           new element (both value-1 and value+1 already block it).
 * Example : BST of [8, 5, 9, 2, 7, 1]  ->  true   (leaf 1: range is 1..1, nothing fits)
 *
 * Approach: Pass the allowed range (min, max) down the tree.
 *           At a leaf, if min == max there is no room -> dead end.
 *           Root range is [1, infinity].
 * Time: O(n)   Space: O(h)
 */
public class Q05_BSTDeadEnd {

    static boolean isDeadEnd(Node node, int min, int max) {
        if (node == null) return false;
        if (node.left == null && node.right == null) return min == max;   // leaf with no room
        return isDeadEnd(node.left, min, node.data - 1)
            || isDeadEnd(node.right, node.data + 1, max);
    }

    public static void main(String[] args) {
        System.out.println(isDeadEnd(buildBST(8, 5, 9, 2, 7, 1), 1, Integer.MAX_VALUE));   // true
        System.out.println(isDeadEnd(buildBST(8, 7, 10, 2, 9, 13), 1, Integer.MAX_VALUE)); // true (9: 9..9)
        System.out.println(isDeadEnd(buildBST(8, 5, 12, 3, 15), 1, Integer.MAX_VALUE));    // false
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
