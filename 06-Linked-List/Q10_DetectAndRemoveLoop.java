/*
 * Q10. Detect and Remove Loop in a Linked List
 * Companies: Accolite, Amazon, D-E-Shaw, Hike, MakeMyTrip, Paytm, Qualcomm, Samsung, Walmart, Adobe ...
 *
 * Problem : If the list has a loop, break it so the list becomes linear.
 * Example : 1 -> 3 -> 4 -> (back to 3)  ->  1 -> 3 -> 4
 *
 * Approach: Floyd's algorithm.
 *   1. slow/fast meet inside the loop.
 *   2. Move slow back to head; move both 1 step at a time -> they meet at the loop START.
 *   3. Walk from the start to the last node of the loop and set its next = null.
 * Time: O(n)   Space: O(1)
 */
public class Q10_DetectAndRemoveLoop {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static void removeLoop(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) break;                 // step 1: meeting point
        }
        if (fast == null || fast.next == null) return;   // no loop

        slow = head;                                  // step 2: find loop start
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        Node loopStart = slow;

        Node last = loopStart;                        // step 3: find last node in loop
        while (last.next != loopStart) last = last.next;
        last.next = null;                             // break the loop
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(3);
        head.next.next = new Node(4);
        head.next.next.next = head.next;              // loop: 4 -> 3

        removeLoop(head);

        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.next) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim());     // 1 3 4
    }
}
