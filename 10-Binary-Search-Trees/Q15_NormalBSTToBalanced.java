import java.util.ArrayList;
import java.util.List;

/*
 * Q15. Convert a Normal BST to a Balanced BST
 * Companies: Paytm
 *
 * Problem : A skewed BST (like 4 -> 3 -> 2 -> 1) should be rebuilt into a height-balanced BST.
 * Example : skewed [4, 3, 2, 1]  ->  height 4 becomes height 3
 *
 * Approach: 1. Inorder traversal -> sorted list of nodes.
 *           2. Build a balanced tree: middle element = root, left half -> left subtree,
 *              right half -> right subtree (recursively).
 * Time: O(n)   Space: O(n)
 */
public class Q15_NormalBSTToBalanced {

    static void storeInorder(Node node, List<Node> nodes) {
        if (node == null) return;
        storeInorder(node.left, nodes);
        nodes.add(node);
        storeInorder(node.right, nodes);
    }

    static Node buildBalanced(List<Node> nodes, int start, int end) {
        if (start > end) return null;
        int mid = (start + end) / 2;
        Node root = nodes.get(mid);                       // middle becomes root
        root.left = buildBalanced(nodes, start, mid - 1);
        root.right = buildBalanced(nodes, mid + 1, end);
        return root;
    }

    static int height(Node node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }

    public static void main(String[] args) {
        Node root = buildBST(4, 3, 2, 1);                 // completely skewed
        System.out.println("Height before: " + height(root)); // 4
        List<Node> nodes = new ArrayList<>();
        storeInorder(root, nodes);
        root = buildBalanced(nodes, 0, nodes.size() - 1);
        System.out.println("Height after: " + height(root));  // 3
        inorderPrint(root);                                   // 1 2 3 4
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
