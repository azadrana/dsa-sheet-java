/*
 * Q22. Construct Binary Tree from String with Brackets
 * Companies: Microsoft, Morgan Stanley, OYO Rooms, Payu, Samsung, Snapdeal, Flipkart
 *
 * Problem : "4(2(3)(1))(6(5))" means root 4, left subtree 2(3)(1), right subtree 6(5).
 *           Build the tree.
 * Example : "4(2(3)(1))(6(5))"  ->  preorder 4 2 3 1 6 5
 *
 * Approach: Recursive parsing with a global index:
 *   read the number -> node; if next is '(' parse left child, skip ')';
 *   if next is '(' again parse right child, skip ')'.
 * Time: O(n)   Space: O(h)
 */
public class Q22_TreeFromBracketString {

    static int index = 0;

    static Node parse(String s) {
        if (index >= s.length()) return null;
        int sign = 1, number = 0;
        if (s.charAt(index) == '-') { sign = -1; index++; }           // negative numbers
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            number = number * 10 + (s.charAt(index++) - '0');         // read full number
        }
        Node node = new Node(sign * number);

        if (index < s.length() && s.charAt(index) == '(') {           // left child
            index++;
            node.left = parse(s);
            index++;                                                  // skip ')'
        }
        if (index < s.length() && s.charAt(index) == '(') {           // right child
            index++;
            node.right = parse(s);
            index++;
        }
        return node;
    }

    static void preorder(Node node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.data).append(" ");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        preorder(parse("4(2(3)(1))(6(5))"), sb);
        System.out.println(sb.toString().trim()); // 4 2 3 1 6 5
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
