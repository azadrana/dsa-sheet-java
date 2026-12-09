/*
 * Five rate limiting algorithms, all limiting to "3 requests per 1000 ms".
 * Time is passed in explicitly (milliseconds) so the output is deterministic.
 *
 *   Fixed window          - counter per calendar window; allows bursts at window edges
 *   Sliding window log    - keep timestamps of recent requests; exact but memory heavy
 *   Sliding window counter- weighted mix of previous + current window; cheap approximation
 *   Token bucket          - tokens refill at a steady rate; allows short bursts up to capacity
 *   Leaky bucket          - queue drains at a fixed rate; smooths traffic
 */
import java.util.*;

public class RateLimiterAlgorithms {

    interface Limiter { boolean allow(long now); }

    static class FixedWindow implements Limiter {
        final int limit; final long window; long windowStart = -1; int count = 0;
        FixedWindow(int limit, long window) { this.limit = limit; this.window = window; }
        public boolean allow(long now) {
            long current = now / window * window;           // start of this window
            if (current != windowStart) { windowStart = current; count = 0; }
            return ++count <= limit;
        }
    }

    static class SlidingWindowLog implements Limiter {
        final int limit; final long window; final Deque<Long> log = new ArrayDeque<>();
        SlidingWindowLog(int limit, long window) { this.limit = limit; this.window = window; }
        public boolean allow(long now) {
            while (!log.isEmpty() && log.peekFirst() <= now - window) log.pollFirst();   // drop old timestamps
            if (log.size() < limit) { log.addLast(now); return true; }
            return false;
        }
    }

    static class SlidingWindowCounter implements Limiter {
        final int limit; final long window; long currentStart = 0; int current = 0, previous = 0;
        SlidingWindowCounter(int limit, long window) { this.limit = limit; this.window = window; }
        public boolean allow(long now) {
            long start = now / window * window;
            if (start != currentStart) {
                previous = (start - currentStart == window) ? current : 0;   // keep only the directly previous window
                current = 0;
                currentStart = start;
            }
            double previousWeight = 1.0 - (double) (now - start) / window;   // how much of the previous window overlaps
            double estimate = previous * previousWeight + current;
            if (estimate < limit) { current++; return true; }
            return false;
        }
    }

    static class TokenBucket implements Limiter {
        final int capacity; final double refillPerMs; double tokens; long last = 0;
        TokenBucket(int capacity, double perSecond) { this.capacity = capacity; this.refillPerMs = perSecond / 1000; this.tokens = capacity; }
        public boolean allow(long now) {
            tokens = Math.min(capacity, tokens + (now - last) * refillPerMs);
            last = now;
            if (tokens >= 1) { tokens--; return true; }
            return false;
        }
    }

    static class LeakyBucket implements Limiter {
        final int capacity; final double leakPerMs; double water = 0; long last = 0;
        LeakyBucket(int capacity, double perSecond) { this.capacity = capacity; this.leakPerMs = perSecond / 1000; }
        public boolean allow(long now) {
            water = Math.max(0, water - (now - last) * leakPerMs);   // requests drain out at a fixed rate
            last = now;
            if (water + 1 <= capacity) { water++; return true; }     // room in the queue
            return false;
        }
    }

    static String run(Limiter limiter, long[] times) {
        StringBuilder sb = new StringBuilder();
        for (long t : times) sb.append(limiter.allow(t) ? "Y" : "n");
        return sb.toString();
    }

    public static void main(String[] args) {
        // Burst at the END of window 0 and the START of window 1, then a request much later
        long[] times = {900, 950, 990, 1000, 1010, 1050, 1500, 2600};
        System.out.println("request times (ms): " + Arrays.toString(times));
        System.out.println("limit: 3 per 1000 ms   (Y = allowed, n = rejected with HTTP 429)\n");
        System.out.println("fixed window          " + run(new FixedWindow(3, 1000), times) + "   <- 6 requests within 110 ms got through (edge burst)");
        System.out.println("sliding window log    " + run(new SlidingWindowLog(3, 1000), times));
        System.out.println("sliding window counter " + run(new SlidingWindowCounter(3, 1000), times)
                + "   <- estimate at 1010 = 3 x 0.99 + 0 = 2.97 < 3, so one slips through (approximation)");
        System.out.println("token bucket          " + run(new TokenBucket(3, 3), times));
        System.out.println("leaky bucket          " + run(new LeakyBucket(3, 3), times));
    }
}
/* Expected output:
request times (ms): [900, 950, 990, 1000, 1010, 1050, 1500, 2600]
limit: 3 per 1000 ms   (Y = allowed, n = rejected with HTTP 429)

fixed window          YYYYYYnY   <- 6 requests within 110 ms got through (edge burst)
sliding window log    YYYnnnnY
sliding window counter YYYnYnYY   <- estimate at 1010 = 3 x 0.99 + 0 = 2.97 < 3, so one slips through (approximation)
token bucket          YYYnnnYY
leaky bucket          YYYnnnYY
*/
