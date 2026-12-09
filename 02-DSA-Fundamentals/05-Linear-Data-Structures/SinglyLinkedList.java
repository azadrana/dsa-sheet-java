/*
 * Singly Linked List
 * Each node stores a value and a pointer to the NEXT node. The list only remembers `head`.
 *    head -> [10|*] -> [20|*] -> [30|null]
 *   add at front : O(1)
 *   add at end   : O(n) (O(1) if we also keep a tail pointer, done below)
 *   search / get(i) : O(n) (no random access)
 *   delete a value : O(n) to find it, O(1) to unlink
 */
public class SinglyLinkedList {

    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    static class MyLinkedList {
        Node head;
        Node tail;
        int size;

        void addFirst(int value) {
            Node node = new Node(value);
            node.next = head;              // new node points to old head
            head = node;                   // new node becomes head
            if (tail == null) tail = node; // list was empty
            size++;
        }

        void addLast(int value) {
            Node node = new Node(value);
            if (head == null) {            // empty list
                head = tail = node;
            } else {
                tail.next = node;          // old tail points to new node
                tail = node;
            }
            size++;
        }

        // Remove first node with this value. Returns true if found.
        boolean remove(int value) {
            if (head == null) return false;
            if (head.value == value) {     // removing the head
                head = head.next;
                if (head == null) tail = null;
                size--;
                return true;
            }
            Node previous = head;
            while (previous.next != null && previous.next.value != value) {
                previous = previous.next;  // stop one node BEFORE the target
            }
            if (previous.next == null) return false;     // not found
            if (previous.next == tail) tail = previous;  // removing the tail
            previous.next = previous.next.next;          // skip over the target
            size--;
            return true;
        }

        boolean contains(int value) {
            for (Node current = head; current != null; current = current.next) {
                if (current.value == value) return true;
            }
            return false;
        }

        // Reverse in place with three pointers (the most asked linked list question)
        void reverse() {
            Node previous = null;
            Node current = head;
            tail = head;
            while (current != null) {
                Node nextNode = current.next;   // 1. remember the rest
                current.next = previous;        // 2. flip the arrow
                previous = current;             // 3. move both pointers one step
                current = nextNode;
            }
            head = previous;
        }

        @Override
        public String toString() {
            StringBuilder text = new StringBuilder();
            for (Node current = head; current != null; current = current.next) {
                text.append(current.value).append(current.next != null ? " -> " : "");
            }
            return text.append(" (size ").append(size).append(")").toString();
        }
    }

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        System.out.println(list);                 // 10 -> 20 -> 30 (size 3)
        System.out.println(list.contains(20));    // true
        list.remove(20);
        System.out.println(list);                 // 10 -> 30 (size 2)
        list.addLast(40);
        list.reverse();
        System.out.println(list);                 // 40 -> 30 -> 10 (size 3)
    }
}
