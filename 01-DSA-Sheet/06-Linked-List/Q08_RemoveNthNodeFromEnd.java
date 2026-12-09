/*
 * Q8. Remove Nth Node From End of List  (LeetCode 19)
 * Companies: Accolite, Adobe, Amazon, Citicorp, FactSet, Hike, Morgan Stanley, Qualcomm, Samsung, Flipkart ...
 *
 * Problem : Remove the nth node from the end in one pass.
 * Example : 1 -> 2 -> 3 -> 4 -> 5, n = 2  ->  1 -> 2 -> 3 -> 5
 *
 * Approach: Two pointers. Move 'fast' n steps ahead. Then move both until fast reaches
 *           the last node. Now 'slow' is just before the node to delete.
 *           A dummy node handles deleting the head.
 * Time: O(n)   Space: O(1)
 */
public class Q08_RemoveNthNodeFromEnd {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node removeNthFromEnd(Node head, int n) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node fast = dummy, slow = dummy;

        for (int i = 0; i < n; i++) fast = fast.next;   // gap of n nodes
        while (fast.next != null) {                     // move both together
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;                     // delete the target node
        return dummy.next;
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
        print(removeNthFromEnd(build(1, 2, 3, 4, 5), 2)); // 1 -> 2 -> 3 -> 5
    }
}
