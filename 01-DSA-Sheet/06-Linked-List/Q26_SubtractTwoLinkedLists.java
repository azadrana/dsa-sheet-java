/*
 * Q26. Subtract Two Numbers Represented as Linked Lists
 * Companies: Amazon, Goldman Sachs
 *
 * Problem : Return (bigger number - smaller number) as a linked list.
 * Example : 1 -> 0 -> 0  and  1 -> 2  ->  8 -> 8   (100 - 12 = 88)
 *
 * Approach:
 *   1. Remove leading zeros and find which number is bigger (by length, then digit by digit).
 *   2. Reverse both, subtract digit by digit with borrow (bigger - smaller).
 *   3. Reverse the result and remove leading zeros.
 * Time: O(n + m)   Space: O(1) extra
 */
public class Q26_SubtractTwoLinkedLists {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node subtract(Node first, Node second) {
        first = trimZeros(first);
        second = trimZeros(second);
        if (compare(first, second) < 0) {           // make 'first' the bigger number
            Node temp = first; first = second; second = temp;
        }

        Node a = reverse(first), b = reverse(second);
        Node dummy = new Node(0), tail = dummy;
        int borrow = 0;
        while (a != null) {
            int diff = a.data - borrow - (b != null ? b.data : 0);
            if (diff < 0) { diff += 10; borrow = 1; }   // borrow from next digit
            else borrow = 0;
            tail.next = new Node(diff);
            tail = tail.next;
            a = a.next;
            if (b != null) b = b.next;
        }
        Node result = trimZeros(reverse(dummy.next));
        return result == null ? new Node(0) : result;
    }

    static int compare(Node a, Node b) {           // compares two numbers (no leading zeros)
        int lenA = length(a), lenB = length(b);
        if (lenA != lenB) return lenA - lenB;
        while (a != null) {
            if (a.data != b.data) return a.data - b.data;
            a = a.next;
            b = b.next;
        }
        return 0;
    }

    static int length(Node head) {
        int len = 0;
        for (Node n = head; n != null; n = n.next) len++;
        return len;
    }

    static Node trimZeros(Node head) {
        while (head != null && head.data == 0 && head.next != null) head = head.next;
        return head;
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
        print(subtract(build(1, 0, 0), build(1, 2)));    // 8 -> 8
        print(subtract(build(1, 2), build(1, 0, 0)));    // 8 -> 8
    }
}
