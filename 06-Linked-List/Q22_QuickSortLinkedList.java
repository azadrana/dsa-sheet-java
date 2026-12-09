/*
 * Q22. QuickSort on Singly Linked List   [IMPORTANT]
 * Companies: Paytm
 *
 * Problem : Sort a singly linked list using QuickSort.
 * Example : 10 -> 5 -> 20 -> 3 -> 15  ->  3 -> 5 -> 10 -> 15 -> 20
 *
 * Approach: Take the head as pivot. Split the rest into two lists:
 *           'smaller' (< pivot) and 'greater' (>= pivot).
 *           Sort both recursively and join:  sorted(smaller) + pivot + sorted(greater).
 * Time: O(n log n) average, O(n^2) worst   Space: O(log n) average recursion
 */
public class Q22_QuickSortLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node quickSort(Node head) {
        if (head == null || head.next == null) return head;

        Node pivot = head;
        Node smallDummy = new Node(0), bigDummy = new Node(0);
        Node smallTail = smallDummy, bigTail = bigDummy;

        for (Node current = head.next; current != null; current = current.next) {   // partition
            if (current.data < pivot.data) { smallTail.next = current; smallTail = current; }
            else { bigTail.next = current; bigTail = current; }
        }
        smallTail.next = null;
        bigTail.next = null;

        Node sortedSmall = quickSort(smallDummy.next);   // sort both parts
        Node sortedBig = quickSort(bigDummy.next);

        pivot.next = sortedBig;                          // pivot -> bigger part
        if (sortedSmall == null) return pivot;
        Node tail = sortedSmall;
        while (tail.next != null) tail = tail.next;
        tail.next = pivot;                               // smaller part -> pivot
        return sortedSmall;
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
        print(quickSort(build(10, 5, 20, 3, 15))); // 3 -> 5 -> 10 -> 15 -> 20
    }
}
