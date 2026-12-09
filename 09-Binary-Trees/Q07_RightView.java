import java.util.ArrayList;
import java.util.List;

/*
 * Q7. Right View of Binary Tree  (LeetCode 199)
 * Companies: Amdocs
 *
 * Problem : Nodes visible from the right side (last node of each level).
 * Example : [1, 2, 3, null, 5, null, 4]  ->  [1, 3, 4]
 *
 * Approach: DFS visiting RIGHT child first; first node seen at each new level is visible.
 * Time: O(n)   Space: O(h)
 */
public class Q07_RightView {

    static void rightView(Node node, int level, List<Integer> result) {
        if (node == null) return;
        if (level == result.size()) result.add(node.data);   // first node seen at this level
        rightView(node.right, level + 1, result);            // right first
        rightView(node.left, level + 1, result);
    }

    public static void main(String[] args) {
        List<Integer> result = new ArrayList<>();
        rightView(build(1, 2, 3, null, 5, null, 4), 0, result);
        System.out.println(result); // [1, 3, 4]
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
