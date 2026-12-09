/*
 * Q11. Flatten BST to Sorted List
 * Companies: Microsoft
 *
 * Problem : Convert the BST into a "linked list" using right pointers only (left = null),
 *           in increasing order.
 * Example : BST of [5, 3, 7, 2, 4, 6, 8]  ->  2 3 4 5 6 7 8
 *
 * Approach: Inorder traversal with a 'prev' pointer starting at a dummy node.
 *           For each visited node: prev.right = node, node.left = null, prev = node.
 * Time: O(n)   Space: O(h)
 */
public class Q11_FlattenBSTToSortedList {

    static Node prev;

    static void flatten(Node node) {
        if (node == null) return;
        flatten(node.left);
        prev.right = node;        // link in sorted order
        node.left = null;         // no left links in the list
        prev = node;
        flatten(node.right);
    }

    public static void main(String[] args) {
        Node root = buildBST(5, 3, 7, 2, 4, 6, 8);
        Node dummy = new Node(-1);
        prev = dummy;
        flatten(root);

        StringBuilder sb = new StringBuilder();
        for (Node n = dummy.right; n != null; n = n.right) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 2 3 4 5 6 7 8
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
