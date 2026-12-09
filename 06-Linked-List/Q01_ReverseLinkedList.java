/*
 * Q1. Reverse Linked List  (LeetCode 206)
 * Companies: Sprinklr
 *
 * Problem : Reverse a singly linked list.
 * Example : 1 -> 2 -> 3 -> 4 -> 5  ->  5 -> 4 -> 3 -> 2 -> 1
 *
 * Approach: Iterative with three pointers: prev, current, next.
 *           Turn every node's next pointer backwards one by one.
 * Time: O(n)   Space: O(1)
 */
public class Q01_ReverseLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node reverse(Node head) {
        Node prev = null, current = head;
        while (current != null) {
            Node next = current.next;   // save the rest of the list
            current.next = prev;        // reverse the link
            prev = current;             // move prev forward
            current = next;             // move current forward
        }
        return prev;                    // prev is the new head
    }

    // ---------- helpers ----------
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
        print(reverse(build(1, 2, 3, 4, 5))); // 5 -> 4 -> 3 -> 2 -> 1
    }
}
