/*
 * Q7. Multiply Two Numbers Represented by Linked Lists
 * Companies: Amazon
 *
 * Problem : Each list represents a number (most significant digit first).
 *           Return (num1 * num2) % (10^9 + 7).
 * Example : 3 -> 2 and 2  ->  64
 *
 * Approach: Convert each list to a number while taking modulo at every step
 *           (num = num * 10 + digit), then multiply the two numbers with modulo.
 * Time: O(n + m)   Space: O(1)
 */
public class Q07_MultiplyTwoLinkedLists {

    static final long MOD = 1_000_000_007L;

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static long multiply(Node first, Node second) {
        long num1 = 0, num2 = 0;
        for (Node n = first; n != null; n = n.next) num1 = (num1 * 10 + n.data) % MOD;   // build number 1
        for (Node n = second; n != null; n = n.next) num2 = (num2 * 10 + n.data) % MOD;  // build number 2
        return (num1 * num2) % MOD;
    }

    static Node build(int... values) {
        Node dummy = new Node(0), tail = dummy;
        for (int v : values) { tail.next = new Node(v); tail = tail.next; }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println(multiply(build(3, 2), build(2)));          // 64
        System.out.println(multiply(build(1, 0, 0), build(1, 0)));    // 1000
    }
}
