/*
 * Q16. Segregate Even and Odd Elements in a Linked List
 * Companies: Walmart
 *
 * Problem : Put all even numbers first, then all odd numbers, keeping their relative order.
 * Example : 17 -> 15 -> 8 -> 9 -> 2 -> 4 -> 6  ->  8 -> 2 -> 4 -> 6 -> 17 -> 15 -> 9
 *
 * Approach: Build two separate lists (even and odd) using dummy heads,
 *           then connect even's tail to odd's head.
 * Time: O(n)   Space: O(1)
 */
public class Q16_SegregateEvenOdd {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node segregate(Node head) {
        Node evenDummy = new Node(0), oddDummy = new Node(0);
        Node evenTail = evenDummy, oddTail = oddDummy;

        for (Node current = head; current != null; current = current.next) {
            if (current.data % 2 == 0) { evenTail.next = current; evenTail = current; }  // even list
            else { oddTail.next = current; oddTail = current; }                         // odd list
        }
        oddTail.next = null;              // end of final list
        evenTail.next = oddDummy.next;    // evens followed by odds
        return evenDummy.next;
    }

    static Node build(int... values) {
        Node dummy = new Node(0), tail = dummy;
        for (int v : values) { tail.next = new Node(v); tail = tail.next; }
        return dummy.next;
    }

    static void print(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.next) sb.append(n.data).append(n.next != null ? " -> " : "");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        print(segregate(build(17, 15, 8, 9, 2, 4, 6))); // 8 -> 2 -> 4 -> 6 -> 17 -> 15 -> 9
    }
}
