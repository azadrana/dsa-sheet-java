/*
 * LRU Cache (Least Recently Used), LeetCode 146, a top interview design question
 * A fixed-capacity cache. get and put must be O(1). When full, evict the item that was
 * used least recently.
 *
 * Design: HashMap<key, node>  -> find a node in O(1)
 *       + Doubly linked list  -> keep usage order; move/remove a node in O(1)
 *         head <-> [most recent] <-> ... <-> [least recent] <-> tail
 *
 * Shortcut in real Java: LinkedHashMap with accessOrder = true + removeEldestEntry (shown below).
 */
import java.util.*;

public class LruCache {

    static class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) { this.key = key; this.value = value; }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0), tail = new Node(0, 0);   // dummy nodes

    LruCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        moveToFront(node);                 // it was just used
        return node.value;
    }

    void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {                // update existing
            node.value = value;
            moveToFront(node);
            return;
        }
        if (map.size() == capacity) {      // full -> evict least recently used (before tail)
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node fresh = new Node(key, value);
        addToFront(fresh);
        map.put(key, fresh);
    }

    private void moveToFront(Node node) { remove(node); addToFront(node); }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // The LinkedHashMap shortcut (good to mention in interviews)
    static class SimpleLru<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;
        SimpleLru(int capacity) {
            super(16, 0.75f, true);        // true = order by ACCESS, not insertion
            this.capacity = capacity;
        }
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;      // evict automatically
        }
    }

    public static void main(String[] args) {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));  // 1   (order now: 1, 2)
        cache.put(3, 3);                   // evicts key 2
        System.out.println(cache.get(2));  // -1
        cache.put(4, 4);                   // evicts key 1
        System.out.println(cache.get(1) + " " + cache.get(3) + " " + cache.get(4));  // -1 3 4

        SimpleLru<String, Integer> simple = new SimpleLru<>(2);
        simple.put("a", 1); simple.put("b", 2); simple.get("a"); simple.put("c", 3);
        System.out.println(simple.keySet());   // [a, c]  ("b" was least recently used)
    }
}
