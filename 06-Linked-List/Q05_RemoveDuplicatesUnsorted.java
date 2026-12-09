import java.util.HashSet;

/*
 * Q5. Remove Duplicates from an Unsorted Linked List
 * Companies: Amazon, Intuit
 *
 * Problem : Remove all duplicate values, keeping the first occurrence.
 * Example : 5 -> 2 -> 2 -> 4 -> 5  ->  5 -> 2 -> 4
 *
 * Approach: HashSet of seen values. If the next value is already seen, unlink it.
 * Time: O(n)   Space: O(n)
 */
public class Q05_RemoveDuplicatesUnsorted {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node removeDuplicates(Node head) {
        HashSet<Integer> seen = new HashSet<>();
        Node current = head, prev = null;

        while (current != null) {
            if (seen.contains(current.data)) {
                prev.next = current.next;       // duplicate -> unlink it
            } else {
                seen.add(current.data);         // first time -> keep it
                prev = current;
            }
            current = current.next;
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
        print(removeDuplicates(build(5, 2, 2, 4, 5))); // 5 -> 2 -> 4
    }
}
