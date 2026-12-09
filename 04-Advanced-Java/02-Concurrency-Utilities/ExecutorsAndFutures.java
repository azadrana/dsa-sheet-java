/*
 * java.util.concurrent part 1: ExecutorService (thread pools), Callable/Future,
 * CompletableFuture (async pipelines), invokeAll
 */
import java.util.*;
import java.util.concurrent.*;

public class ExecutorsAndFutures {

    static int slowSquare(int n) {
        sleep(100);                       // pretend this is a network / DB call
        return n * n;
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws Exception {
        // ---------- 1. Thread pool: reuse a fixed number of threads ----------
        ExecutorService pool = Executors.newFixedThreadPool(4);

        // Runnable -> no result
        pool.execute(() -> System.out.println("fire-and-forget task ran"));

        // Callable -> returns a result through a Future
        Future<Integer> future = pool.submit(() -> slowSquare(7));
        System.out.println("doing other work while the task runs...");
        System.out.println("result: " + future.get());            // get() BLOCKS until done -> 49

        // ---------- 2. Parallel speed-up with invokeAll ----------
        List<Callable<Integer>> tasks = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            int n = i;
            tasks.add(() -> slowSquare(n));
        }
        long start = System.currentTimeMillis();
        int sum = 0;
        for (Future<Integer> f : pool.invokeAll(tasks)) sum += f.get();
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("sum of squares 1..4 = " + sum + ", ran in parallel: " + (elapsed < 350)); // 30, true

        // ---------- 3. Timeouts and exceptions ----------
        Future<Integer> slow = pool.submit(() -> { sleep(2000); return 1; });
        try {
            slow.get(100, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("timed out, cancelling: " + slow.cancel(true));   // true
        }
        Future<Integer> failing = pool.submit(() -> { throw new IllegalStateException("boom"); });
        try {
            failing.get();
        } catch (ExecutionException e) {
            System.out.println("task failed with: " + e.getCause().getMessage());   // boom
        }

        // ALWAYS shut pools down, otherwise the JVM keeps running
        pool.shutdown();
        System.out.println("terminated: " + pool.awaitTermination(5, TimeUnit.SECONDS));   // true

        // ---------- 4. CompletableFuture: non-blocking pipelines ----------
        ExecutorService ioPool = Executors.newFixedThreadPool(3);

        CompletableFuture<String> userFuture =
                CompletableFuture.supplyAsync(() -> { sleep(100); return "Asha"; }, ioPool);     // fetch user
        CompletableFuture<Integer> ordersFuture =
                CompletableFuture.supplyAsync(() -> { sleep(100); return 3; }, ioPool);          // fetch orders

        String summary = userFuture
                .thenCombine(ordersFuture, (user, orders) -> user + " has " + orders + " orders") // both ready
                .thenApply(String::toUpperCase)                                                  // transform
                .join();                                                                         // wait at the end
        System.out.println(summary);                              // ASHA HAS 3 ORDERS

        // Chaining dependent calls + error handling
        String price = CompletableFuture.supplyAsync(() -> "PHONE-42", ioPool)
                .thenCompose(id -> CompletableFuture.supplyAsync(() -> {   // next async call uses the result
                    if (id.startsWith("PHONE")) throw new RuntimeException("price service down");
                    return "999";
                }, ioPool))
                .exceptionally(error -> "price unavailable")              // fallback value
                .join();
        System.out.println(price);                                // price unavailable

        // Wait for many
        List<CompletableFuture<Integer>> all = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            int n = i;
            all.add(CompletableFuture.supplyAsync(() -> slowSquare(n), ioPool));
        }
        CompletableFuture.allOf(all.toArray(new CompletableFuture[0])).join();
        System.out.println(all.stream().map(CompletableFuture::join).toList());   // [1, 4, 9]

        ioPool.shutdown();
    }
}
