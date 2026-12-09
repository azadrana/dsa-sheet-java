/*
 * Q25. Clone a Linked List with Next and Random Pointer  (LeetCode 138)
 * Companies: Trilogy
 *
 * Problem : Each node has next and random (any node or null). Make a deep copy.
 *
 * Approach: O(1) extra space "interleaving" trick:
 *   1. Insert a copy right after each original:  A -> A' -> B -> B' ...
 *   2. Set copy.random = original.random.next
 *   3. Separate the two lists.
 *   (Easier alternative: HashMap<original, copy> in O(n) space.)
 * Time: O(n)   Space: O(1) extra
 */
public class Q25_CloneWithRandomPointer {

    static class Node {
        int data;
        Node next, random;
        Node(int data) { this.data = data; }
    }

    static Node cloneList(Node head) {
        if (head == null) return null;

        for (Node n = head; n != null; n = n.next.next) {      // step 1: insert copies
            Node copy = new Node(n.data);
            copy.next = n.next;
            n.next = copy;
        }
        for (Node n = head; n != null; n = n.next.next) {      // step 2: random pointers
            if (n.random != null) n.next.random = n.random.next;
        }
        Node copyHead = head.next;                             // step 3: separate lists
        for (Node n = head; n != null; n = n.next) {
            Node copy = n.next;
            n.next = copy.next;                                // restore original
            if (copy.next != null) copy.next = copy.next.next; // link copies
        }
        return copyHead;
    }

    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(2), c = new Node(3);
        a.next = b; b.next = c;
        a.random = c; b.random = a; c.random = b;

        Node clone = cloneList(a);
        StringBuilder sb = new StringBuilder();
        for (Node n = clone; n != null; n = n.next) {
            sb.append(n.data).append("(random=").append(n.random.data).append(") ");
        }
        System.out.println(sb.toString().trim());              // 1(random=3) 2(random=1) 3(random=2)
        System.out.println("Deep copy: " + (clone != a));      // true
    }
}
