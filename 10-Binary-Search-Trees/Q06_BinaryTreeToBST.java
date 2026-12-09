import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Q6. Binary Tree to BST (keep the same structure)
 * Companies: HSBC
 *
 * Problem : Convert a binary tree into a BST without changing its shape.
 * Example : tree 10(2(8, 4), 7)  ->  8(4(2, 7), 10)   inorder: 2 4 7 8 10
 *
 * Approach: 1. Store all values (any traversal) and sort them.
 *           2. Do an inorder traversal and overwrite node values with the sorted values
 *              (inorder of a BST must be sorted).
 * Time: O(n log n)   Space: O(n)
 */
public class Q06_BinaryTreeToBST {

    static int index = 0;

    static void collect(Node node, List<Integer> values) {
        if (node == null) return;
        values.add(node.data);
        collect(node.left, values);
        collect(node.right, values);
    }

    static void fillInorder(Node node, List<Integer> sorted) {
        if (node == null) return;
        fillInorder(node.left, sorted);
        node.data = sorted.get(index++);      // next smallest value
        fillInorder(node.right, sorted);
    }

    public static void main(String[] args) {
        Node root = new Node(10);             // build a normal (non-BST) tree by hand
        root.left = new Node(2);
        root.right = new Node(7);
        root.left.left = new Node(8);
        root.left.right = new Node(4);

        List<Integer> values = new ArrayList<>();
        collect(root, values);
        Collections.sort(values);
        fillInorder(root, values);
        inorderPrint(root);                   // 2 4 7 8 10
        System.out.println("root = " + root.data); // 8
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
