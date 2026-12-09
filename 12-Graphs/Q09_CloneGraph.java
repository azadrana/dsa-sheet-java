import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Q9. Clone Graph  (LeetCode 133)
 * Companies: Google, MAQ Software, Apple, Facebook
 *
 * Problem : Deep copy a connected undirected graph given one node.
 * Example : 1-2, 2-3, 3-4, 4-1 (square)  ->  identical new graph
 *
 * Approach: DFS with a HashMap original -> copy. When visiting a node, create its copy,
 *           store it in the map FIRST (handles cycles), then clone all neighbours.
 * Time: O(V + E)   Space: O(V)
 */
public class Q09_CloneGraph {

    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int val) { this.val = val; }
    }

    static HashMap<Node, Node> copies = new HashMap<>();

    static Node cloneGraph(Node node) {
        if (node == null) return null;
        if (copies.containsKey(node)) return copies.get(node);   // already cloned
        Node copy = new Node(node.val);
        copies.put(node, copy);                                   // store before recursion
        for (Node next : node.neighbors) copy.neighbors.add(cloneGraph(next));
        return copy;
    }

    public static void main(String[] args) {
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        n1.neighbors.add(n2); n1.neighbors.add(n4);
        n2.neighbors.add(n1); n2.neighbors.add(n3);
        n3.neighbors.add(n2); n3.neighbors.add(n4);
        n4.neighbors.add(n1); n4.neighbors.add(n3);

        Node clone = cloneGraph(n1);
        StringBuilder sb = new StringBuilder();
        for (Node nb : clone.neighbors) sb.append(nb.val).append(" ");
        System.out.println("Clone of 1 has neighbours: " + sb.toString().trim()); // 2 4
        System.out.println("Different object: " + (clone != n1));                 // true
    }
}
