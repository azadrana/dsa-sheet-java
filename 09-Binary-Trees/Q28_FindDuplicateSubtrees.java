import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q28. Find all Duplicate Subtrees  (LeetCode 652)
 * Companies: Ola
 *
 * Problem : Return the root value of every subtree that appears more than once
 *           (report each duplicate shape once).
 * Example : [1,2,3,4,null,2,4,null,null,4]  ->  roots [4, 2]  (subtrees "4" and "2-4")
 *
 * Approach: Serialize each subtree (post-order) and count serializations in a HashMap.
 *           When a count becomes exactly 2, record that root.
 * Time: O(n^2) worst   Space: O(n^2)
 */
public class Q28_FindDuplicateSubtrees {

    static HashMap<String, Integer> count = new HashMap<>();
    static List<Integer> duplicates = new ArrayList<>();

    static String serialize(Node node) {
        if (node == null) return "#";
        String key = serialize(node.left) + "," + serialize(node.right) + "," + node.data;
        count.put(key, count.getOrDefault(key, 0) + 1);
        if (count.get(key) == 2) duplicates.add(node.data);   // report once
        return key;
    }

    public static void main(String[] args) {
        serialize(build(1, 2, 3, 4, null, 2, 4, null, null, 4));
        System.out.println(duplicates); // [4, 2]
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
