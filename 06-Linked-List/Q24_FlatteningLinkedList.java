/*
 * Q24. Flattening a Linked List
 * Companies: 24*7 Innovation Labs, Amazon, Flipkart, Goldman Sachs, Microsoft, Paytm, Qualcomm, Snapdeal, Visa
 *
 * Problem : Each node has 'next' (to the next column head) and 'bottom' (a sorted list
 *           going down). Flatten everything into one sorted list using 'bottom' pointers.
 * Example : 5 -> 10 -> 19 -> 28
 *           |    |     |     |
 *           7    20    22    35
 *           |          |     |
 *           8          50    40
 *           |                |
 *           30               45
 *           -> 5 7 8 10 19 20 22 28 30 35 40 45 50
 *
 * Approach: Every column is sorted. Recursively flatten the list to the right, then merge
 *           the current column with it (just like merging two sorted lists).
 * Time: O(N * columns)   Space: O(columns) recursion
 */
public class Q24_FlatteningLinkedList {

    static class Node {
        int data;
        Node next, bottom;
        Node(int data) { this.data = data; }
    }

    static Node flatten(Node root) {
        if (root == null || root.next == null) return root;
        root.next = flatten(root.next);          // flatten everything on the right
        return merge(root, root.next);           // merge current column with it
    }

    static Node merge(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) { tail.bottom = a; a = a.bottom; }
            else { tail.bottom = b; b = b.bottom; }
            tail = tail.bottom;
            tail.next = null;                    // result uses only bottom pointers
        }
        tail.bottom = (a != null) ? a : b;
        return dummy.bottom;
    }

    static Node column(int... values) {          // builds one vertical list
        Node head = new Node(values[0]), tail = head;
        for (int i = 1; i < values.length; i++) { tail.bottom = new Node(values[i]); tail = tail.bottom; }
        return head;
    }

    public static void main(String[] args) {
        Node c1 = column(5, 7, 8, 30), c2 = column(10, 20), c3 = column(19, 22, 50), c4 = column(28, 35, 40, 45);
        c1.next = c2; c2.next = c3; c3.next = c4;

        StringBuilder sb = new StringBuilder();
        for (Node n = flatten(c1); n != null; n = n.bottom) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 5 7 8 10 19 20 22 28 30 35 40 45 50
    }
}
