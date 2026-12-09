/*
 * Q6. Sort a Linked List of 0s, 1s and 2s
 * Companies: Microsoft, Amazon, MakeMyTrip
 *
 * Problem : The list contains only 0, 1 and 2. Sort it.
 * Example : 1 -> 2 -> 2 -> 1 -> 2 -> 0 -> 2 -> 2  ->  0 -> 1 -> 1 -> 2 -> 2 -> 2 -> 2 -> 2
 *
 * Approach: Count how many 0s, 1s and 2s there are, then overwrite node values in order.
 * Time: O(n)   Space: O(1)
 */
public class Q06_Sort012LinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node sortList(Node head) {
        int[] count = new int[3];
        for (Node n = head; n != null; n = n.next) count[n.data]++;   // count 0s, 1s, 2s

        Node current = head;
        for (int value = 0; value < 3; value++) {
            while (count[value]-- > 0) {     // write 'value' count[value] times
                current.data = value;
                current = current.next;
            }
        }
        return head;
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
        print(sortList(build(1, 2, 2, 1, 2, 0, 2, 2)));
    }
}
