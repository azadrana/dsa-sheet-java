/*
 * Fast & Slow Pointers (Floyd's tortoise and hare)
 * slow moves 1 step, fast moves 2 steps.
 *  - If there is a cycle, fast eventually meets slow inside it.
 *  - When fast reaches the end, slow is at the MIDDLE.
 *  - Cycle start: after they meet, move one pointer to head; step both by 1; they meet at the start.
 * Time O(n), Space O(1)
 */
public class FastSlowPointers {

    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;                      // for even length: the second middle
    }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    static Node cycleStart(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {                 // met inside the cycle
                Node pointer = head;
                while (pointer != slow) {       // distance head->start == meet->start
                    pointer = pointer.next;
                    slow = slow.next;
                }
                return pointer;
            }
        }
        return null;
    }

    // Happy number: replace n by the sum of squares of its digits; does it reach 1?
    // The sequence either reaches 1 or loops -> cycle detection on numbers.
    static boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = squareDigits(slow);
            fast = squareDigits(squareDigits(fast));
        } while (slow != fast);
        return slow == 1;
    }

    static int squareDigits(int n) {
        int sum = 0;
        while (n > 0) { int d = n % 10; sum += d * d; n /= 10; }
        return sum;
    }

    public static void main(String[] args) {
        Node[] nodes = new Node[6];
        for (int i = 0; i < 6; i++) nodes[i] = new Node(i + 1);       // 1..6
        for (int i = 0; i < 5; i++) nodes[i].next = nodes[i + 1];

        System.out.println(middle(nodes[0]).value);       // 4
        System.out.println(hasCycle(nodes[0]));           // false
        nodes[5].next = nodes[2];                         // 6 -> 3 creates a cycle
        System.out.println(hasCycle(nodes[0]));           // true
        System.out.println(cycleStart(nodes[0]).value);   // 3
        System.out.println(isHappy(19) + " " + isHappy(2)); // true false
    }
}
