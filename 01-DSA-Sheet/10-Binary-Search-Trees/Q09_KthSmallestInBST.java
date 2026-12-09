import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q9. Kth Smallest Element in a BST  (LeetCode 230)
 * Companies: Accolite, Amazon, Google
 *
 * Problem : Find the kth smallest value.
 * Example : BST of [5, 3, 6, 2, 4, 1], k = 3  ->  3
 *
 * Approach: Iterative inorder traversal with a stack (inorder = sorted order).
 *           Stop at the kth popped node.
 * Time: O(h + k)   Space: O(h)
 */
public class Q09_KthSmallestInBST {

    static int kthSmallest(Node root, int k) {
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {         // go as far left as possible
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();            // next smallest
            if (--k == 0) return current.data;
            current = current.right;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(kthSmallest(buildBST(5, 3, 6, 2, 4, 1), 3)); // 3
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
