/*
 * HashMap from scratch (separate chaining)
 *
 * 1. hash(key) -> bucket index = (hashCode & 0x7fffffff) % capacity
 * 2. Each bucket holds a small linked list of entries (to handle COLLISIONS:
 *    different keys landing in the same bucket).
 * 3. put: if the key exists in the bucket -> update value, else add a new entry.
 * 4. When size / capacity > LOAD FACTOR (0.75), double the capacity and REHASH every
 *    entry (indexes change because capacity changed).
 *
 * Average O(1) for put/get/remove when keys spread well. Worst O(n) if everything collides
 * (Java 8+ turns a long bucket into a red-black tree -> O(log n) worst).
 */
public class HashMapImplementation {

    static class MyHashMap<K, V> {

        private static class Entry<K, V> {
            K key;
            V value;
            Entry<K, V> next;
            Entry(K key, V value, Entry<K, V> next) { this.key = key; this.value = value; this.next = next; }
        }

        private Entry<K, V>[] buckets;
        private int size = 0;
        private static final double LOAD_FACTOR = 0.75;

        @SuppressWarnings("unchecked")
        MyHashMap() { buckets = new Entry[4]; }

        private int indexFor(K key, int capacity) {
            int hash = (key == null) ? 0 : key.hashCode();
            return (hash & 0x7fffffff) % capacity;   // & removes the sign bit -> non-negative
        }

        void put(K key, V value) {
            int index = indexFor(key, buckets.length);
            for (Entry<K, V> e = buckets[index]; e != null; e = e.next) {
                if (java.util.Objects.equals(e.key, key)) {   // same key -> update
                    e.value = value;
                    return;
                }
            }
            buckets[index] = new Entry<>(key, value, buckets[index]);   // add at bucket head
            size++;
            if (size > LOAD_FACTOR * buckets.length) resize();
        }

        V get(K key) {
            int index = indexFor(key, buckets.length);
            for (Entry<K, V> e = buckets[index]; e != null; e = e.next) {
                if (java.util.Objects.equals(e.key, key)) return e.value;
            }
            return null;
        }

        V remove(K key) {
            int index = indexFor(key, buckets.length);
            Entry<K, V> previous = null;
            for (Entry<K, V> e = buckets[index]; e != null; previous = e, e = e.next) {
                if (java.util.Objects.equals(e.key, key)) {
                    if (previous == null) buckets[index] = e.next;   // removing bucket head
                    else previous.next = e.next;
                    size--;
                    return e.value;
                }
            }
            return null;
        }

        int size() { return size; }

        @SuppressWarnings("unchecked")
        private void resize() {
            Entry<K, V>[] old = buckets;
            buckets = new Entry[old.length * 2];
            System.out.println("  (resize " + old.length + " -> " + buckets.length + ", rehashing)");
            for (Entry<K, V> head : old) {
                for (Entry<K, V> e = head; e != null; e = e.next) {
                    int index = indexFor(e.key, buckets.length);   // new index with new capacity
                    buckets[index] = new Entry<>(e.key, e.value, buckets[index]);
                }
            }
        }
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> ages = new MyHashMap<>();
        ages.put("Asha", 21);
        ages.put("Ravi", 23);
        ages.put("Neha", 22);
        ages.put("Aman", 24);          // 4 > 0.75 * 4 -> resize to 8
        ages.put("Ravi", 25);          // update existing key
        System.out.println(ages.get("Ravi"));    // 25
        System.out.println(ages.get("Zoya"));    // null
        System.out.println(ages.remove("Asha")); // 21
        System.out.println(ages.size());         // 3
    }
}
