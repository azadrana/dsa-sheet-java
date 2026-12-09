/*
 * Q23. Sum of Two Linked Lists (Add Two Numbers)
 * Companies: Accolite, Amazon, Flipkart, MakeMyTrip, Microsoft, Morgan Stanley, Qualcomm, Snapdeal
 *
 * Problem : Two numbers are stored as lists (most significant digit first). Return their sum as a list.
 * Example : 4 -> 5  +  3 -> 4 -> 5  ->  3 -> 9 -> 0    (45 + 345 = 390)
 *
 * Approach: Reverse both lists so we can add from the last digit (like on paper),
 *           add digit by digit with carry, then reverse the result.
 * Time: O(n + m)   Space: O(1) extra (besides the answer)
 */
public class Q23_AddTwoNumbersLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node addTwoLists(Node first, Node second) {
        first = reverse(first);
        second = reverse(second);
        Node dummy = new Node(0), tail = dummy;
        int carry = 0;

        while (first != null || second != null || carry != 0) {
            int sum = carry;
            if (first != null) { sum += first.data; first = first.next; }
            if (second != null) { sum += second.data; second = second.next; }
            tail.next = new Node(sum % 10);      // current digit
            tail = tail.next;
            carry = sum / 10;                    // carry for next digit
        }
        return reverse(dummy.next);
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
        print(addTwoLists(build(4, 5), build(3, 4, 5))); // 3 -> 9 -> 0
    }
}
