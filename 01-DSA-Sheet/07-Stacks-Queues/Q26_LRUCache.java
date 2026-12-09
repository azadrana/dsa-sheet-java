import java.util.HashMap;

/*
 * Q26. LRU Cache Implementation  (LeetCode 146)
 * Companies: Microsoft, Uber, Alibaba
 *
 * Problem : Design a cache with fixed capacity. get(key) and put(key, value) in O(1).
 *           When full, remove the Least Recently Used item.
 *
 * Approach: HashMap (key -> node) + Doubly Linked List (order of use).
 *   - Most recently used node sits right after 'head'; least recently used before 'tail'.
 *   - get: move the node to the front.
 *   - put: update/insert at the front; if over capacity remove the node before 'tail'.
 * Time: O(1) per operation   Space: O(capacity)
 */
public class Q26_LRUCache {

    static class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) { this.key = key; this.value = value; }
    }

    int capacity;
    HashMap<Integer, Node> map = new HashMap<>();
    Node head = new Node(0, 0), tail = new Node(0, 0);   // dummy boundaries

    Q26_LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node);                 // move to front = mark as recently used
        addToFront(node);
        return node.value;
    }

    void put(int key, int value) {
        if (map.containsKey(key)) remove(map.get(key));   // old version goes away
        Node node = new Node(key, value);
        addToFront(node);
        map.put(key, node);
        if (map.size() > capacity) {                      // too many -> evict LRU
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
    }

    void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        Q26_LRUCache cache = new Q26_LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 1
        cache.put(3, 3);                  // evicts key 2
        System.out.println(cache.get(2)); // -1
        cache.put(4, 4);                  // evicts key 1
        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 4
    }
}
