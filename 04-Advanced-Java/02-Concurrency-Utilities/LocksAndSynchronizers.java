/*
 * java.util.concurrent part 2: ReentrantLock, ReadWriteLock, CountDownLatch, Semaphore,
 * BlockingQueue, ConcurrentHashMap atomic updates
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.*;

public class LocksAndSynchronizers {

    // ReentrantLock: like synchronized, but with tryLock, timeouts, fairness
    static class BankAccount {
        private final Lock lock = new ReentrantLock();
        private int balance = 100;

        boolean withdraw(int amount) {
            lock.lock();
            try {                                   // ALWAYS unlock in finally
                if (balance < amount) return false;
                balance -= amount;
                return true;
            } finally {
                lock.unlock();
            }
        }

        int balance() { return balance; }
    }

    // ReadWriteLock: many readers at once, writers exclusive (good for read-heavy caches)
    static class Cache {
        private final Map<String, String> data = new HashMap<>();
        private final ReadWriteLock rw = new ReentrantReadWriteLock();

        String get(String key) {
            rw.readLock().lock();
            try { return data.get(key); } finally { rw.readLock().unlock(); }
        }

        void put(String key, String value) {
            rw.writeLock().lock();
            try { data.put(key, value); } finally { rw.writeLock().unlock(); }
        }
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(5);

        // ---------- ReentrantLock ----------
        BankAccount account = new BankAccount();
        List<Future<Boolean>> results = new ArrayList<>();
        for (int i = 0; i < 5; i++) results.add(pool.submit(() -> account.withdraw(30)));
        int successes = 0;
        for (Future<Boolean> r : results) if (r.get()) successes++;
        System.out.println("withdrawals ok: " + successes + ", balance: " + account.balance()); // 3, 10

        // tryLock: don't wait forever (helps avoid deadlocks)
        Lock lock = new ReentrantLock();
        lock.lock();
        Future<Boolean> got = pool.submit(() -> lock.tryLock(50, TimeUnit.MILLISECONDS));
        System.out.println("other thread got the lock: " + got.get());   // false
        lock.unlock();

        // ---------- ReadWriteLock ----------
        Cache cache = new Cache();
        cache.put("lang", "Java");
        System.out.println("cache: " + cache.get("lang"));               // Java

        // ---------- CountDownLatch: wait until N tasks finish ----------
        CountDownLatch servicesReady = new CountDownLatch(3);
        for (String service : List.of("db", "cache", "queue")) {
            pool.submit(() -> {
                // ... start the service ...
                servicesReady.countDown();          // one less to wait for
            });
        }
        servicesReady.await();                      // blocks until the count reaches 0
        System.out.println("all 3 services started");

        // ---------- Semaphore: allow at most N threads at once ----------
        Semaphore connections = new Semaphore(2);   // e.g. only 2 DB connections
        AtomicInteger maxInside = new AtomicInteger(), inside = new AtomicInteger();
        List<Future<?>> users = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            users.add(pool.submit(() -> {
                connections.acquireUninterruptibly();
                try {
                    maxInside.accumulateAndGet(inside.incrementAndGet(), Math::max);
                    Thread.sleep(30);
                    inside.decrementAndGet();
                } catch (InterruptedException ignored) {
                } finally {
                    connections.release();
                }
            }));
        }
        for (Future<?> u : users) u.get();
        System.out.println("max threads inside at once: " + maxInside.get());   // 2

        // ---------- BlockingQueue: producer-consumer without wait/notify ----------
        BlockingQueue<String> orders = new ArrayBlockingQueue<>(2);
        pool.submit(() -> {
            for (String o : List.of("o1", "o2", "o3", "DONE")) orders.put(o);   // blocks when full
            return null;
        });
        List<String> processed = new ArrayList<>();
        while (true) {
            String order = orders.take();           // blocks when empty
            if (order.equals("DONE")) break;
            processed.add(order);
        }
        System.out.println("processed " + processed);                  // processed [o1, o2, o3]

        // ---------- ConcurrentHashMap: atomic compound updates ----------
        ConcurrentHashMap<String, Integer> hits = new ConcurrentHashMap<>();
        List<Future<?>> clicks = new ArrayList<>();
        for (int i = 0; i < 1000; i++) clicks.add(pool.submit(() -> hits.merge("home", 1, Integer::sum)));
        for (Future<?> c : clicks) c.get();
        System.out.println("hits: " + hits.get("home"));               // hits: 1000
        // NOT safe: if (!map.containsKey(k)) map.put(k, v);  -> use putIfAbsent / computeIfAbsent

        pool.shutdown();
    }
}
