/*
 * Q3. Merge Two Sorted Lists  (LeetCode 21)
 * Companies: Accolite, Amazon, Belzabar, Brocade, FactSet, Flipkart, MakeMyTrip, Microsoft, Oracle, Samsung ...
 *
 * Problem : Merge two sorted linked lists into one sorted list.
 * Example : 1->2->4 and 1->3->4  ->  1->1->2->3->4->4
 *
 * Approach: Dummy node + tail pointer. Always attach the smaller head and move it forward.
 *           Attach whatever is left at the end.
 * Time: O(n + m)   Space: O(1)
 */
public class Q03_MergeTwoSortedLists {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node merge(Node a, Node b) {
        Node dummy = new Node(0);       // fake head makes code simple
        Node tail = dummy;

        while (a != null && b != null) {
            if (a.data <= b.data) { tail.next = a; a = a.next; }  // take from a
            else { tail.next = b; b = b.next; }                  // take from b
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;   // attach the remaining part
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
        print(merge(build(1, 2, 4), build(1, 3, 4))); // 1 -> 1 -> 2 -> 3 -> 4 -> 4
    }
}
