/*
 * Q19. Sort a Bitonic Doubly Linked List
 * Companies: Morgan Stanley
 *
 * Problem : The DLL first increases then decreases. Sort it in increasing order.
 * Example : 2 <-> 5 <-> 7 <-> 12 <-> 10 <-> 6 <-> 4 <-> 1  ->  1 2 4 5 6 7 10 12
 *
 * Approach: Find the first node where the value drops. Split there.
 *           Reverse the decreasing part (it becomes increasing).
 *           Merge the two sorted lists.
 * Time: O(n)   Space: O(1)
 */
public class Q19_SortBitonicDLL {

    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    static Node sort(Node head) {
        Node current = head;
        while (current.next != null && current.data <= current.next.data) current = current.next;
        if (current.next == null) return head;          // already increasing

        Node secondHead = current.next;                 // start of decreasing part
        current.next = null;                            // split
        secondHead.prev = null;

        secondHead = reverse(secondHead);               // decreasing -> increasing
        return merge(head, secondHead);
    }

    static Node reverse(Node head) {
        Node current = head, newHead = null;
        while (current != null) {
            Node temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            newHead = current;
            current = current.prev;
        }
        return newHead;
    }

    static Node merge(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            Node smaller;
            if (a.data <= b.data) { smaller = a; a = a.next; }
            else { smaller = b; b = b.next; }
            tail.next = smaller;
            smaller.prev = tail;                        // keep prev links correct
            tail = smaller;
        }
        Node rest = (a != null) ? a : b;
        tail.next = rest;
        if (rest != null) rest.prev = tail;
        Node head = dummy.next;
        head.prev = null;
        return head;
    }

    public static void main(String[] args) {
        int[] values = {2, 5, 7, 12, 10, 6, 4, 1};
        Node head = new Node(values[0]), tail = head;
        for (int i = 1; i < values.length; i++) {
            Node node = new Node(values[i]);
            tail.next = node; node.prev = tail; tail = node;
        }
        StringBuilder sb = new StringBuilder();
        for (Node n = sort(head); n != null; n = n.next) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 1 2 4 5 6 7 10 12
    }
}
