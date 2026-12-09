import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q31. Serialize and Deserialize Binary Tree  (LeetCode 297)
 * Companies: Flipkart, InMobi, Linkedin, MAQ Software, Microsoft, Paytm, Quikr, Yahoo
 *
 * Problem : Convert a tree to a string and rebuild the same tree from that string.
 * Example : [1, 2, 3, null, null, 4, 5]  ->  "1,2,#,#,3,4,#,#,5,#,#"  ->  same tree
 *
 * Approach: Preorder traversal writing '#' for null children.
 *           Deserialize by reading values in the same preorder using a queue.
 * Time: O(n)   Space: O(n)
 */
public class Q31_SerializeDeserialize {

    static String serialize(Node root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);
        return sb.substring(0, sb.length() - 1);          // remove last comma
    }

    static void write(Node node, StringBuilder sb) {
        if (node == null) { sb.append("#,"); return; }    // mark empty child
        sb.append(node.data).append(",");
        write(node.left, sb);
        write(node.right, sb);
    }

    static Node deserialize(String data) {
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(",")));
        return read(tokens);
    }

    static Node read(Queue<String> tokens) {
        String value = tokens.poll();
        if (value.equals("#")) return null;
        Node node = new Node(Integer.parseInt(value));
        node.left = read(tokens);                         // same order as written
        node.right = read(tokens);
        return node;
    }

    public static void main(String[] args) {
        String data = serialize(build(1, 2, 3, null, null, 4, 5));
        System.out.println(data);                              // 1,2,#,#,3,4,#,#,5,#,#
        System.out.println(serialize(deserialize(data)));      // same string again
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
