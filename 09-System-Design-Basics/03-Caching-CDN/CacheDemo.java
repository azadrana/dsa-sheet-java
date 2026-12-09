/*
 * Caching:
 *   1. LRU eviction (Least Recently Used) with LinkedHashMap
 *   2. Cache-aside (lazy loading) with hit/miss counting
 *   3. TTL expiry with a fake clock
 */
import java.util.*;

public class CacheDemo {

    // 1. LRU cache: accessOrder=true moves an entry to the end on every get/put;
    //    removeEldestEntry evicts the head (least recently used) when full.
    static class LruCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;
        LruCache(int capacity) { super(16, 0.75f, true); this.capacity = capacity; }
        @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
    }

    // A slow "database"
    static class Database {
        int reads = 0;
        String load(String key) { reads++; return "profile-of-" + key; }
    }

    // 2 + 3. Cache-aside with TTL
    static class CacheAside {
        record Entry(String value, long expiresAt) { }
        private final LruCache<String, Entry> cache = new LruCache<>(100);
        private final Database db;
        private final long ttlMs;
        long now = 0;
        int hits = 0, misses = 0;

        CacheAside(Database db, long ttlMs) { this.db = db; this.ttlMs = ttlMs; }

        String get(String key) {
            Entry e = cache.get(key);
            if (e != null && e.expiresAt() > now) { hits++; return e.value(); }    // HIT
            misses++;                                                             // MISS or expired
            String value = db.load(key);                                          // read from DB
            cache.put(key, new Entry(value, now + ttlMs));                        // populate cache
            return value;
        }

        void update(String key) { cache.remove(key); }   // on write: update DB, then INVALIDATE the cache entry
    }

    public static void main(String[] args) {
        System.out.println("1) LRU with capacity 3");
        LruCache<String, Integer> lru = new LruCache<>(3);
        lru.put("A", 1); lru.put("B", 2); lru.put("C", 3);
        lru.get("A");                                    // A becomes most recently used
        lru.put("D", 4);                                 // full → evict least recently used (B)
        System.out.println("  keys (oldest -> newest): " + lru.keySet());

        System.out.println("\n2) Cache-aside, TTL 60 s");
        Database db = new Database();
        CacheAside cache = new CacheAside(db, 60_000);
        for (String user : List.of("u1", "u2", "u1", "u1", "u2")) cache.get(user);
        System.out.println("  5 reads -> hits=" + cache.hits + " misses=" + cache.misses + " dbReads=" + db.reads
                + " hitRatio=" + (100 * cache.hits / 5) + "%");

        cache.now = 61_000;                              // entries expired
        cache.get("u1");
        System.out.println("  after TTL: u1 read again from DB, dbReads=" + db.reads);

        cache.update("u2");                              // profile changed
        cache.get("u2");
        System.out.println("  after update+invalidate: u2 reloaded, dbReads=" + db.reads);
    }
}
/* Expected output:
1) LRU with capacity 3
  keys (oldest -> newest): [C, A, D]

2) Cache-aside, TTL 60 s
  5 reads -> hits=3 misses=2 dbReads=2 hitRatio=60%
  after TTL: u1 read again from DB, dbReads=3
  after update+invalidate: u2 reloaded, dbReads=4
*/
