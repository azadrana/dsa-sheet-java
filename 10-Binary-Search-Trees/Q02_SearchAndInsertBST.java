/*
 * Q2. Binary Search Tree: Search and Insertion
 * Companies: Accolite, Amazon, Microsoft, Paytm, Samsung
 *
 * Problem : Search a value in a BST, and insert a new value keeping the BST property.
 * Example : BST [50,30,20,40,70,60,80]: search 60 -> true; insert 65 -> inorder ... 60 65 70 80
 *
 * Approach: At each node go left if the value is smaller, right if bigger.
 *           Search stops when found or null. Insert places a new node at that null spot.
 * Time: O(h)   Space: O(1) iterative search, O(h) recursive insert
 */
public class Q02_SearchAndInsertBST {

    static boolean search(Node root, int key) {
        while (root != null) {
            if (key == root.data) return true;              // found
            root = (key < root.data) ? root.left : root.right;   // go to the correct side
        }
        return false;
    }

    // insert(...) is in the helper section below (same logic, recursive)

    public static void main(String[] args) {
        Node root = buildBST(50, 30, 20, 40, 70, 60, 80);
        System.out.println(search(root, 60)); // true
        System.out.println(search(root, 65)); // false
        insert(root, 65);
        inorderPrint(root);                   // 20 30 40 50 60 65 70 80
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
