/*
 * Race condition and how to fix it: synchronized, AtomicInteger
 * + wait/notify producer-consumer + how a deadlock happens (and how to avoid it)
 */
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SynchronizationDemo {

    // count++ is NOT atomic: it is read -> add 1 -> write. Two threads can interleave.
    static class UnsafeCounter {
        int count = 0;
        void increment() { count++; }
    }

    static class SynchronizedCounter {
        private int count = 0;
        synchronized void increment() { count++; }    // one thread at a time (lock = this object)
        synchronized int get() { return count; }
    }

    static class AtomicCounter {
        private final AtomicInteger count = new AtomicInteger();
        void increment() { count.incrementAndGet(); } // lock-free, uses CPU compare-and-swap (CAS)
        int get() { return count.get(); }
    }

    static void runInTwoThreads(Runnable work) throws InterruptedException {
        Thread t1 = new Thread(work), t2 = new Thread(work);
        t1.start(); t2.start();
        t1.join(); t2.join();
    }

    // ---------- Producer-consumer with wait/notify ----------
    static class BoundedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;
        BoundedBuffer(int capacity) { this.capacity = capacity; }

        synchronized void put(int value) throws InterruptedException {
            while (queue.size() == capacity) wait();   // full -> release lock and wait
            queue.add(value);
            notifyAll();                               // wake up waiting consumers
        }

        synchronized int take() throws InterruptedException {
            while (queue.isEmpty()) wait();            // empty -> wait (ALWAYS in a while loop)
            int value = queue.poll();
            notifyAll();                               // wake up waiting producers
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final int times = 100_000;

        UnsafeCounter unsafe = new UnsafeCounter();
        runInTwoThreads(() -> { for (int i = 0; i < times; i++) unsafe.increment(); });
        System.out.println("unsafe count is usually LESS than 200000: " + (unsafe.count <= 200_000));

        SynchronizedCounter safe = new SynchronizedCounter();
        runInTwoThreads(() -> { for (int i = 0; i < times; i++) safe.increment(); });
        System.out.println("synchronized: " + safe.get());          // synchronized: 200000

        AtomicCounter atomic = new AtomicCounter();
        runInTwoThreads(() -> { for (int i = 0; i < times; i++) atomic.increment(); });
        System.out.println("atomic: " + atomic.get());              // atomic: 200000

        // synchronized block: lock only the critical part, on a chosen lock object
        Object lock = new Object();
        int[] total = {0};
        runInTwoThreads(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) { total[0]++; }
            }
        });
        System.out.println("block: " + total[0]);                   // block: 2000

        // Producer-consumer
        BoundedBuffer buffer = new BoundedBuffer(2);
        List<Integer> consumed = Collections.synchronizedList(new ArrayList<>());
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) buffer.put(i); } catch (InterruptedException ignored) { }
        });
        Thread consumer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) consumed.add(buffer.take()); } catch (InterruptedException ignored) { }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
        System.out.println("consumed in order: " + consumed);        // consumed in order: [1, 2, 3, 4, 5]

        // Deadlock (explained, not run):
        //   Thread 1: lock(A) then lock(B)
        //   Thread 2: lock(B) then lock(A)
        //   -> each holds one lock and waits forever for the other.
        // Fix: always take locks in the SAME global order (A then B), or use tryLock with a timeout.
        System.out.println("deadlock avoided by consistent lock ordering");
    }
}
