/*
 * Doubly Linked List
 * Each node has `prev` AND `next`, so we can move both ways and delete a known node in O(1).
 *    null <- [10] <-> [20] <-> [30] -> null
 * Using DUMMY head and tail nodes (sentinels) removes all "is the list empty?" special cases.
 * Java's LinkedList is a doubly linked list. Used in LRU Cache (HashMap + DLL).
 */
public class DoublyLinkedList {

    static class Node {
        int value;
        Node prev, next;
        Node(int value) { this.value = value; }
    }

    static class MyDoublyLinkedList {
        Node head = new Node(0);   // dummy, never holds real data
        Node tail = new Node(0);   // dummy
        int size = 0;

        MyDoublyLinkedList() {
            head.next = tail;
            tail.prev = head;
        }

        // Insert `node` right after `before`. O(1)
        private void insertAfter(Node before, Node node) {
            node.prev = before;
            node.next = before.next;
            before.next.prev = node;
            before.next = node;
            size++;
        }

        // Unlink a node we already have a reference to. O(1)
        void unlink(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        Node addFirst(int value) { Node n = new Node(value); insertAfter(head, n); return n; }
        Node addLast(int value)  { Node n = new Node(value); insertAfter(tail.prev, n); return n; }

        int removeFirst() { Node first = head.next; unlink(first); return first.value; }
        int removeLast()  { Node last = tail.prev; unlink(last); return last.value; }

        String forward() {
            StringBuilder text = new StringBuilder("[");
            for (Node n = head.next; n != tail; n = n.next) text.append(n.value).append(n.next != tail ? " <-> " : "");
            return text.append("]").toString();
        }

        String backward() {
            StringBuilder text = new StringBuilder("[");
            for (Node n = tail.prev; n != head; n = n.prev) text.append(n.value).append(n.prev != head ? " <-> " : "");
            return text.append("]").toString();
        }
    }

    public static void main(String[] args) {
        MyDoublyLinkedList list = new MyDoublyLinkedList();
        list.addLast(20);
        Node thirty = list.addLast(30);
        list.addFirst(10);
        list.addLast(40);
        System.out.println(list.forward());     // [10 <-> 20 <-> 30 <-> 40]
        System.out.println(list.backward());    // [40 <-> 30 <-> 20 <-> 10]
        list.unlink(thirty);                    // O(1) delete, no search needed
        System.out.println(list.forward());     // [10 <-> 20 <-> 40]
        System.out.println(list.removeFirst() + " " + list.removeLast());  // 10 40
        System.out.println(list.forward() + " size=" + list.size);         // [20] size=1
    }
}
