/*
 * Q15. Delete Nodes which have a Greater Value on the Right Side
 * Companies: Amazon
 *
 * Problem : Delete every node that has some node with a greater value after it.
 * Example : 12 -> 15 -> 10 -> 11 -> 5 -> 6 -> 2 -> 3  ->  15 -> 11 -> 6 -> 3
 *
 * Approach: Reverse the list. Now walk keeping 'maxSoFar'; delete nodes smaller than it.
 *           Reverse again to restore the order.
 * Time: O(n)   Space: O(1)
 */
public class Q15_DeleteNodesGreaterOnRight {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node compute(Node head) {
        head = reverse(head);                    // now we see right side first
        Node current = head;
        int maxSoFar = head.data;
        while (current.next != null) {
            if (current.next.data < maxSoFar) {
                current.next = current.next.next;   // smaller than something on its right
            } else {
                current = current.next;
                maxSoFar = current.data;            // new maximum
            }
        }
        return reverse(head);                    // restore original direction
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
        print(compute(build(12, 15, 10, 11, 5, 6, 2, 3))); // 15 -> 11 -> 6 -> 3
    }
}
