/*
 * Q32. Binary Tree to Doubly Linked List (in-place, inorder order)
 * Companies: Accolite, Amazon, Goldman Sachs, Microsoft, Morgan Stanley, Salesforce, Snapdeal
 *
 * Problem : Convert the tree into a DLL using left as 'prev' and right as 'next',
 *           in inorder sequence.
 * Example : [10, 12, 15, 25, 30, 36]  ->  25 12 30 10 36 15
 *
 * Approach: Inorder traversal keeping the previously visited node 'prev'.
 *           Link prev.right = current and current.left = prev.
 * Time: O(n)   Space: O(h)
 */
public class Q32_BinaryTreeToDLL {

    static Node head = null, prev = null;

    static void convert(Node node) {
        if (node == null) return;
        convert(node.left);                 // left subtree first (inorder)
        if (prev == null) head = node;      // first node = head of DLL
        else {
            prev.right = node;              // link prev <-> node
            node.left = prev;
        }
        prev = node;
        convert(node.right);
    }

    public static void main(String[] args) {
        convert(build(10, 12, 15, 25, 30, 36));
        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.right) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 25 12 30 10 36 15
    }

    // ---------- helpers: Node + build tree from level order (null = no child) ----------
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node build(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;
        Node root = new Node(values[0]);
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < values.length) {
            Node current = queue.poll();
            if (values[i] != null) { current.left = new Node(values[i]); queue.add(current.left); }
            i++;
            if (i < values.length && values[i] != null) { current.right = new Node(values[i]); queue.add(current.right); }
            i++;
        }
        return root;
    }
}
