/*
 * Q21. Merge Sort for Linked List  (LeetCode 148)   [IMPORTANT]
 * Companies: Accolite, Adobe, Amazon, MAQ Software, Microsoft, Paytm, Veritas
 *
 * Problem : Sort a linked list in O(n log n).
 * Example : 4 -> 2 -> 1 -> 3  ->  1 -> 2 -> 3 -> 4
 *
 * Approach: Merge sort is the best sort for linked lists (no random access needed).
 *   1. Find the middle with slow/fast pointers and split into two halves.
 *   2. Sort both halves recursively.
 *   3. Merge the two sorted halves.
 * Time: O(n log n)   Space: O(log n) recursion
 */
public class Q21_MergeSortLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node mergeSort(Node head) {
        if (head == null || head.next == null) return head;   // 0 or 1 node is sorted

        Node slow = head, fast = head.next;                   // find middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node secondHalf = slow.next;
        slow.next = null;                                     // split into two lists

        Node left = mergeSort(head);                          // sort each half
        Node right = mergeSort(secondHalf);
        return merge(left, right);                            // merge them
    }

    static Node merge(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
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
        print(mergeSort(build(4, 2, 1, 3))); // 1 -> 2 -> 3 -> 4
    }
}
