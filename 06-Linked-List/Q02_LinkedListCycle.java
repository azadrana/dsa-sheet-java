/*
 * Q2. Linked List Cycle  (LeetCode 141)
 * Companies: Accolite, Amazon, D-E-Shaw, Hike, MakeMyTrip, Paytm, Qualcomm, Samsung, Walmart, Adobe ...
 *
 * Problem : Check if the linked list has a cycle (loop).
 * Example : 1 -> 2 -> 3 -> 4 -> (back to 2)  ->  true
 *
 * Approach: Floyd's Tortoise and Hare. slow moves 1 step, fast moves 2 steps.
 *           If there is a loop, fast will eventually meet slow.
 * Time: O(n)   Space: O(1)
 */
public class Q02_LinkedListCycle {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;            // 1 step
            fast = fast.next.next;       // 2 steps
            if (slow == fast) return true;  // they met -> loop
        }
        return false;                    // fast reached the end -> no loop
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        System.out.println(hasCycle(head));     // false
        head.next.next.next.next = head.next;   // 4 -> 2 creates a loop
        System.out.println(hasCycle(head));     // true
    }
}
