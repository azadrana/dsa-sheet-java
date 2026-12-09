/*
 * Q11. Get the Intersection Point of Two Linked Lists  (LeetCode 160)
 * Companies: Amazon
 *
 * Problem : Two lists merge at some node (Y shape). Find that node.
 * Example : A: 3 -> 6 -> 9 \
 *                           15 -> 30
 *           B:      10     /          ->  15
 *
 * Approach: Two pointers. When pointer A reaches the end, jump to head B (and vice versa).
 *           Both travel lenA + lenB steps, so they meet at the intersection (or both null).
 * Time: O(n + m)   Space: O(1)
 */
public class Q11_IntersectionPoint {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node getIntersection(Node headA, Node headB) {
        Node a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;   // switch lists at the end
            b = (b == null) ? headA : b.next;
        }
        return a;                               // meeting node (or null)
    }

    public static void main(String[] args) {
        Node common = new Node(15);
        common.next = new Node(30);

        Node headA = new Node(3);
        headA.next = new Node(6);
        headA.next.next = new Node(9);
        headA.next.next.next = common;

        Node headB = new Node(10);
        headB.next = common;

        Node result = getIntersection(headA, headB);
        System.out.println(result == null ? "No intersection" : result.data); // 15
    }
}
