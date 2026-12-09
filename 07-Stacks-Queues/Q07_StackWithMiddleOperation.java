/*
 * Q7. Design a Stack with Middle Operation
 * Companies: MAQ Software
 *
 * Problem : Support push, pop, findMiddle, deleteMiddle — all in O(1).
 *
 * Approach: Doubly Linked List + a 'middle' pointer.
 *   push: new node at head. When count becomes odd, middle moves one step towards head (prev).
 *   pop : remove head. When count becomes even, middle moves one step away (next).
 *   (head = top of stack; middle = element at position ceil(count / 2) from the bottom)
 * Time: O(1) for all operations   Space: O(n)
 */
public class Q07_StackWithMiddleOperation {

    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    static Node head = null, middle = null;
    static int count = 0;

    static void push(int x) {
        Node node = new Node(x);
        node.next = head;                    // new node on top
        if (head != null) head.prev = node;
        head = node;
        count++;
        if (count == 1) middle = node;       // first element is the middle
        else if (count % 2 == 1) middle = middle.prev;   // odd count -> middle moves up
    }

    static int pop() {
        if (head == null) return -1;
        int value = head.data;
        head = head.next;
        if (head != null) head.prev = null;
        count--;
        if (count == 0) middle = null;
        else if (count % 2 == 0) middle = middle.next;   // even count -> middle moves down
        return value;
    }

    static int findMiddle() {
        return middle == null ? -1 : middle.data;
    }

    static void deleteMiddle() {
        if (middle == null) return;
        if (middle == head) { pop(); return; }
        Node before = middle.prev, after = middle.next;   // before = closer to top
        before.next = after;
        if (after != null) after.prev = before;
        count--;
        middle = (count % 2 == 0) ? after : before;       // keep middle correct
    }

    public static void main(String[] args) {
        push(11); push(22); push(33); push(44); push(55); push(66); push(77);
        System.out.println("Middle: " + findMiddle());   // 44
        System.out.println("Pop: " + pop());             // 77
        System.out.println("Pop: " + pop());             // 66
        System.out.println("Middle: " + findMiddle());   // 33
        deleteMiddle();
        System.out.println("Middle after delete: " + findMiddle()); // 22  (stack is now 11 22 44 55)
    }
}
