/*
 * Q4. Delete a Node without Head Pointer  (LeetCode 237)
 * Companies: Amazon, Goldman Sachs, Kritikal Solutions, Microsoft, Samsung, Visa
 *
 * Problem : You are given only the node to delete (not the head). It is not the last node.
 * Example : 1 -> 2 -> 3 -> 4, delete node 3  ->  1 -> 2 -> 4
 *
 * Approach: We can't reach the previous node, so copy the NEXT node's data into this node
 *           and delete the next node instead.
 * Time: O(1)   Space: O(1)
 */
public class Q04_DeleteWithoutHead {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static void deleteNode(Node node) {
        node.data = node.next.data;     // copy next node's value
        node.next = node.next.next;     // skip the next node
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);

        deleteNode(head.next.next);     // delete node with value 3

        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.next) sb.append(n.data).append(" ");
        System.out.println(sb.toString().trim()); // 1 2 4
    }
}
