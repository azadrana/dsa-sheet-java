import java.util.PriorityQueue;

/*
 * Q20. Merge K Sorted Lists  (LeetCode 23)
 * Companies: Microsoft, Ola, eBay
 *
 * Problem : Merge k sorted linked lists into one sorted list.
 * Example : [1->4->5, 1->3->4, 2->6]  ->  1->1->2->3->4->4->5->6
 *
 * Approach: Min-Heap holding the current head of each list.
 *           Repeatedly take the smallest node, attach it, and push its next node.
 * Time: O(N log k)  N = total nodes   Space: O(k)
 */
public class Q20_MergeKSortedLists {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    static Node mergeKLists(Node[] lists) {
        PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> a.data - b.data);
        for (Node head : lists) if (head != null) minHeap.add(head);   // first node of each list

        Node dummy = new Node(0), tail = dummy;
        while (!minHeap.isEmpty()) {
            Node smallest = minHeap.poll();          // smallest among all heads
            tail.next = smallest;
            tail = smallest;
            if (smallest.next != null) minHeap.add(smallest.next);    // next from same list
        }
        return dummy.next;
    }

    static Node build(int... values) {
        Node dummy = new Node(0), tail = dummy;
        for (int v : values) { tail.next = new Node(v); tail = tail.next; }
        return dummy.next;
    }

    static void print(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.next) sb.append(n.data).append(n.next != null ? " -> " : "");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Node[] lists = {build(1, 4, 5), build(1, 3, 4), build(2, 6)};
        print(mergeKLists(lists)); // 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
    }
}
