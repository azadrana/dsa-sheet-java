/*
 * Q12. Flatten a Linked List with Next and Child Pointers  (LeetCode 430 style)
 * Companies: Google
 *
 * Problem : Each node has 'next' and 'child'. A child points to another list
 *           (which may have its own children). Flatten so that every child list comes
 *           right after its parent node (depth-first).
 * Example : 1 - 2 - 3 - 4
 *                   |
 *                   7 - 8
 *                   |
 *                   11
 *           ->  1 2 3 7 11 8 4   (11 is the child of 7, so it comes right after 7)
 *
 * Approach: Walk the list. When a node has a child:
 *           find the tail of the child list, connect tail -> node.next,
 *           node.next = child, child = null. Keep walking (the merged child
 *           list will be processed too, so deeper levels are handled).
 * Time: O(n)   Space: O(1)
 */
public class Q12_FlattenMultilevelList {

    static class Node {
        int data;
        Node next, child;
        Node(int data) { this.data = data; }
    }

    static Node flatten(Node head) {
        Node current = head;
        while (current != null) {
            if (current.child != null) {
                Node childTail = current.child;
                while (childTail.next != null) childTail = childTail.next;  // end of child list

                childTail.next = current.next;   // child list -> rest of the list
                current.next = current.child;    // node -> child list
                current.child = null;            // remove child pointer
            }
            current = current.next;
        }
        return head;
    }

    public static void main(String[] args) {
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        n1.next = n2; n2.next = n3; n3.next = n4;
        Node n7 = new Node(7), n8 = new Node(8), n11 = new Node(11);
        n3.child = n7; n7.next = n8;
        n7.child = n11;

        StringBuilder sb = new StringBuilder();
        for (Node n = flatten(n1); n != null; n = n.next) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 1 2 3 7 11 8 4
    }
}
