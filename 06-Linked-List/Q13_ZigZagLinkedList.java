/*
 * Q13. Linked List in Zig-Zag Fashion
 * Companies: Microsoft
 *
 * Problem : Rearrange so that  a < b > c < d > e < f ...  (swapping data only).
 * Example : 11 -> 15 -> 20 -> 5 -> 10  ->  11 -> 20 -> 5 -> 15 -> 10
 *
 * Approach: Walk once with a flag. Expected '<' : if current > next, swap.
 *           Expected '>' : if current < next, swap. Flip the flag each step.
 * Time: O(n)   Space: O(1)
 */
public class Q13_ZigZagLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static void zigZag(Node head) {
        boolean expectLess = true;                         // first relation is '<'
        for (Node current = head; current != null && current.next != null; current = current.next) {
            boolean wrong = expectLess ? current.data > current.next.data
                                       : current.data < current.next.data;
            if (wrong) {                                   // swap values to fix the order
                int temp = current.data;
                current.data = current.next.data;
                current.next.data = temp;
            }
            expectLess = !expectLess;                      // alternate < and >
        }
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
        Node head = build(11, 15, 20, 5, 10);
        zigZag(head);
        print(head); // 11 -> 20 -> 5 -> 15 -> 10
    }
}
