/*
 * Q14. Reverse a Doubly Linked List
 * Companies: Walmart
 *
 * Problem : Reverse a doubly linked list.
 * Example : 3 <-> 4 <-> 5  ->  5 <-> 4 <-> 3
 *
 * Approach: For every node swap its prev and next pointers.
 *           The last node visited becomes the new head.
 * Time: O(n)   Space: O(1)
 */
public class Q14_ReverseDoublyLinkedList {

    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    static Node reverse(Node head) {
        Node current = head, newHead = head;
        while (current != null) {
            Node temp = current.prev;      // swap prev and next
            current.prev = current.next;
            current.next = temp;
            newHead = current;             // last processed node = new head
            current = current.prev;        // move forward (prev is the old next)
        }
        return newHead;
    }

    public static void main(String[] args) {
        Node a = new Node(3), b = new Node(4), c = new Node(5);
        a.next = b; b.prev = a; b.next = c; c.prev = b;

        StringBuilder sb = new StringBuilder();
        for (Node n = reverse(a); n != null; n = n.next) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 5 4 3
    }
}
