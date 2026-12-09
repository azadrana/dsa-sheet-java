/*
 * Q17. Point to Next Higher Value Node in a Linked List with an Arbitrary Pointer
 * Companies: GeekyAnts
 *
 * Problem : Each node has 'next' and 'arbit' (initially null). Make arbit pointers form
 *           a sorted (increasing) list, and return the smallest node.
 * Example : 5 -> 10 -> 2 -> 3   ->  arbit order: 2 -> 3 -> 5 -> 10
 *
 * Approach: Copy next into arbit (so arbit forms the same list), then run
 *           Merge Sort on the list using the 'arbit' links. 'next' stays untouched.
 * Time: O(n log n)   Space: O(log n) recursion
 */
public class Q17_PointToNextHigherNode {

    static class Node {
        int data;
        Node next, arbit;
        Node(int data) { this.data = data; }
    }

    static Node populateArbit(Node head) {
        for (Node n = head; n != null; n = n.next) n.arbit = n.next;  // arbit = next initially
        return mergeSort(head);
    }

    static Node mergeSort(Node head) {
        if (head == null || head.arbit == null) return head;
        Node slow = head, fast = head.arbit;            // find middle using arbit links
        while (fast != null && fast.arbit != null) {
            slow = slow.arbit;
            fast = fast.arbit.arbit;
        }
        Node secondHalf = slow.arbit;
        slow.arbit = null;                              // split
        return merge(mergeSort(head), mergeSort(secondHalf));
    }

    static Node merge(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) { tail.arbit = a; a = a.arbit; }
            else { tail.arbit = b; b = b.arbit; }
            tail = tail.arbit;
        }
        tail.arbit = (a != null) ? a : b;
        return dummy.arbit;
    }

    public static void main(String[] args) {
        Node head = new Node(5);
        head.next = new Node(10);
        head.next.next = new Node(2);
        head.next.next.next = new Node(3);

        StringBuilder sb = new StringBuilder();
        for (Node n = populateArbit(head); n != null; n = n.arbit) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 2 3 5 10
    }
}
