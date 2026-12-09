/*
 * Q18. Rearrange a Given Linked List In-Place
 * Companies: Ola, Uber
 *
 * Problem : L0 -> L1 -> ... -> Ln  ->  L0 -> Ln -> L1 -> Ln-1 -> ...  (in place)
 * Example : 1 -> 2 -> 3 -> 4  ->  1 -> 4 -> 2 -> 3
 *
 * Approach: Same as Reorder List (Q09):
 *   find middle -> reverse second half -> merge alternately.
 * Time: O(n)   Space: O(1)
 */
public class Q18_RearrangeInPlace {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static void rearrange(Node head) {
        if (head == null || head.next == null) return;
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {   // middle
            slow = slow.next;
            fast = fast.next.next;
        }
        Node second = reverse(slow.next);                        // reverse second half
        slow.next = null;

        Node first = head;
        while (second != null) {                                 // weave both halves
            Node nextFirst = first.next, nextSecond = second.next;
            first.next = second;
            second.next = nextFirst;
            first = nextFirst;
            second = nextSecond;
        }
    }

    static Node reverse(Node head) {
        Node prev = null;
        while (head != null) {
            Node next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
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
        Node head = build(1, 2, 3, 4);
        rearrange(head);
        print(head); // 1 -> 4 -> 2 -> 3
    }
}
