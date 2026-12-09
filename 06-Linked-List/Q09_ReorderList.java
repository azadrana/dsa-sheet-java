/*
 * Q9. Reorder List  (LeetCode 143)
 * Companies: Amazon, Microsoft, OYO Rooms, Intuit
 *
 * Problem : L0 -> L1 -> ... -> Ln   becomes   L0 -> Ln -> L1 -> Ln-1 -> L2 -> ...
 * Example : 1 -> 2 -> 3 -> 4 -> 5  ->  1 -> 5 -> 2 -> 4 -> 3
 *
 * Approach: 3 steps:
 *   1. Find the middle (slow/fast pointers).
 *   2. Reverse the second half.
 *   3. Merge both halves alternately.
 * Time: O(n)   Space: O(1)
 */
public class Q09_ReorderList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static void reorder(Node head) {
        if (head == null || head.next == null) return;

        Node slow = head, fast = head;               // step 1: middle
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node prev = null, current = slow.next;       // step 2: reverse second half
        slow.next = null;                            // cut the list into two
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        Node first = head, second = prev;            // step 3: merge alternately
        while (second != null) {
            Node firstNext = first.next, secondNext = second.next;
            first.next = second;
            second.next = firstNext;
            first = firstNext;
            second = secondNext;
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
        Node head = build(1, 2, 3, 4, 5);
        reorder(head);
        print(head); // 1 -> 5 -> 2 -> 4 -> 3
    }
}
