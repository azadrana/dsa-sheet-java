import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/*
 * Q16. Merge Two BSTs (print all elements in sorted order)
 * Companies: DE Shaw India
 *
 * Problem : Return all values of both BSTs in sorted order.
 * Example : BST1 [5, 3, 6, 2, 4], BST2 [2, 1, 3, 7, 6]  ->  [1, 2, 2, 3, 3, 4, 5, 6, 6, 7]
 *
 * Approach: Two iterative inorder traversals running together (two stacks).
 *           Each step, pop the smaller of the two "current" nodes — like merging two sorted arrays.
 * Time: O(n + m)   Space: O(h1 + h2)
 */
public class Q16_MergeTwoBSTs {

    static List<Integer> merge(Node root1, Node root2) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> s1 = new ArrayDeque<>(), s2 = new ArrayDeque<>();
        Node a = root1, b = root2;

        while (a != null || b != null || !s1.isEmpty() || !s2.isEmpty()) {
            while (a != null) { s1.push(a); a = a.left; }    // go left in tree 1
            while (b != null) { s2.push(b); b = b.left; }    // go left in tree 2

            if (s2.isEmpty() || (!s1.isEmpty() && s1.peek().data <= s2.peek().data)) {
                Node node = s1.pop();                        // tree 1 has the smaller value
                result.add(node.data);
                a = node.right;
            } else {
                Node node = s2.pop();                        // tree 2 has the smaller value
                result.add(node.data);
                b = node.right;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(merge(buildBST(5, 3, 6, 2, 4), buildBST(2, 1, 3, 7, 6)));
        // [1, 2, 2, 3, 3, 4, 5, 6, 6, 7]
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
