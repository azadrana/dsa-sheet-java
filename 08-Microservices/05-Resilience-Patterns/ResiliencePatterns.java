/*
 * Resilience patterns used between microservices (what Resilience4j gives you, built by hand):
 *   1. Retry with exponential backoff + jitter
 *   2. Circuit breaker (CLOSED -> OPEN -> HALF_OPEN -> CLOSED)
 *   3. Rate limiter (token bucket)
 *   4. Bulkhead (limit concurrent calls)
 *   5. Fallback
 * A fake clock is used instead of Thread.sleep so the output is always the same.
 */
import java.util.*;
import java.util.function.*;

public class ResiliencePatterns {

    // A controllable clock: time only moves when we say so
    static class FakeClock {
        long nowMs = 0;
        void advance(long ms) { nowMs += ms; }
    }

    // A remote service that fails for the first N calls (simulates a temporary outage)
    static class FlakyService {
        private int failuresLeft;
        int calls = 0;
        FlakyService(int failures) { this.failuresLeft = failures; }
        String call() {
            calls++;
            if (failuresLeft > 0) { failuresLeft--; throw new RuntimeException("503 Service Unavailable"); }
            return "OK";
        }
    }

    // ---------- 1. Retry with exponential backoff ----------
    static String retry(Supplier<String> action, int maxAttempts, long baseDelayMs, FakeClock clock) {
        for (int attempt = 1; ; attempt++) {
            try {
                String result = action.get();
                System.out.println("  attempt " + attempt + " -> " + result);
                return result;
            } catch (RuntimeException e) {
                System.out.println("  attempt " + attempt + " -> failed: " + e.getMessage());
                if (attempt == maxAttempts) throw e;                     // give up
                long delay = baseDelayMs * (1L << (attempt - 1));        // 100, 200, 400 ... (doubles)
                // In real code add random jitter: delay + random(0, delay/2), so clients don't retry in sync
                System.out.println("  waiting " + delay + " ms");
                clock.advance(delay);
            }
        }
    }

    // ---------- 2. Circuit breaker ----------
    enum State { CLOSED, OPEN, HALF_OPEN }

    static class CircuitBreaker {
        private final int failureThreshold;      // consecutive failures that open the circuit
        private final long openDurationMs;       // how long to stay OPEN before testing again
        private final FakeClock clock;
        private State state = State.CLOSED;
        private int failures = 0;
        private long openedAt;

        CircuitBreaker(int failureThreshold, long openDurationMs, FakeClock clock) {
            this.failureThreshold = failureThreshold;
            this.openDurationMs = openDurationMs;
            this.clock = clock;
        }

        String call(Supplier<String> action, Supplier<String> fallback) {
            if (state == State.OPEN) {
                if (clock.nowMs - openedAt >= openDurationMs) {
                    state = State.HALF_OPEN;                              // time to test the service again
                } else {
                    return fallback.get() + " (circuit OPEN, call skipped)"; // fail fast, protect the service
                }
            }
            try {
                String result = action.get();
                failures = 0;
                state = State.CLOSED;                                     // success closes the circuit
                return result;
            } catch (RuntimeException e) {
                failures++;
                if (state == State.HALF_OPEN || failures >= failureThreshold) {
                    state = State.OPEN;                                   // trip (or re-trip) the breaker
                    openedAt = clock.nowMs;
                }
                return fallback.get() + " (call failed)";
            }
        }
        State state() { return state; }
    }

    // ---------- 3. Token bucket rate limiter ----------
    static class TokenBucket {
        private final int capacity;              // max burst
        private final double refillPerMs;        // steady rate
        private double tokens;
        private long lastRefill;
        private final FakeClock clock;

        TokenBucket(int capacity, int tokensPerSecond, FakeClock clock) {
            this.capacity = capacity;
            this.refillPerMs = tokensPerSecond / 1000.0;
            this.tokens = capacity;
            this.clock = clock;
            this.lastRefill = clock.nowMs;
        }

        boolean tryAcquire() {
            long now = clock.nowMs;
            tokens = Math.min(capacity, tokens + (now - lastRefill) * refillPerMs);  // add tokens for elapsed time
            lastRefill = now;
            if (tokens >= 1) { tokens -= 1; return true; }
            return false;                                                 // HTTP 429 Too Many Requests
        }
    }

    // ---------- 4. Bulkhead: at most N calls in flight ----------
    static class Bulkhead {
        private final int maxConcurrent;
        private int inFlight = 0;
        Bulkhead(int maxConcurrent) { this.maxConcurrent = maxConcurrent; }
        boolean tryEnter() {
            if (inFlight >= maxConcurrent) return false;                  // reject instead of piling up
            inFlight++;
            return true;
        }
        void exit() { inFlight--; }
    }

    public static void main(String[] args) {
        FakeClock clock = new FakeClock();

        System.out.println("1) Retry: service fails twice, then works");
        FlakyService flaky = new FlakyService(2);
        retry(flaky::call, 4, 100, clock);
        System.out.println("  total calls = " + flaky.calls + ", time spent waiting = " + clock.nowMs + " ms");

        System.out.println("\n2) Circuit breaker: threshold 3 failures, open for 5000 ms");
        FlakyService down = new FlakyService(4);                          // fails 4 times, then recovers
        CircuitBreaker breaker = new CircuitBreaker(3, 5000, clock);
        Supplier<String> fallback = () -> "cached price";
        for (int i = 1; i <= 5; i++) {
            String result = breaker.call(down::call, fallback);
            System.out.println("  call " + i + ": " + result + " | state=" + breaker.state());
        }
        System.out.println("  remote service was called " + down.calls + " times (calls 4-5 never reached it)");
        clock.advance(5000);
        System.out.println("  ...5000 ms later (HALF_OPEN trial call)");
        System.out.println("  call 6: " + breaker.call(down::call, fallback) + " | state=" + breaker.state());
        clock.advance(5000);
        System.out.println("  call 7: " + breaker.call(down::call, fallback) + " | state=" + breaker.state());

        System.out.println("\n3) Rate limiter: capacity 3, refill 2 tokens/second");
        TokenBucket bucket = new TokenBucket(3, 2, clock);
        StringBuilder burst = new StringBuilder();
        for (int i = 1; i <= 5; i++) burst.append(bucket.tryAcquire() ? "200 " : "429 ");
        System.out.println("  5 requests at once : " + burst.toString().trim());
        clock.advance(1000);
        StringBuilder later = new StringBuilder();
        for (int i = 1; i <= 3; i++) later.append(bucket.tryAcquire() ? "200 " : "429 ");
        System.out.println("  3 requests 1 s later: " + later.toString().trim());

        System.out.println("\n4) Bulkhead: max 2 concurrent calls to the slow payment service");
        Bulkhead bulkhead = new Bulkhead(2);
        List<String> results = new ArrayList<>();
        for (int i = 1; i <= 3; i++) results.add("req" + i + "=" + (bulkhead.tryEnter() ? "accepted" : "rejected"));
        System.out.println("  " + String.join(", ", results));
        bulkhead.exit();                                                   // one call finished
        System.out.println("  after one finishes: req4=" + (bulkhead.tryEnter() ? "accepted" : "rejected"));
    }
}
/* Expected output:
1) Retry: service fails twice, then works
  attempt 1 -> failed: 503 Service Unavailable
  waiting 100 ms
  attempt 2 -> failed: 503 Service Unavailable
  waiting 200 ms
  attempt 3 -> OK
  total calls = 3, time spent waiting = 300 ms

2) Circuit breaker: threshold 3 failures, open for 5000 ms
  call 1: cached price (call failed) | state=CLOSED
  call 2: cached price (call failed) | state=CLOSED
  call 3: cached price (call failed) | state=OPEN
  call 4: cached price (circuit OPEN, call skipped) | state=OPEN
  call 5: cached price (circuit OPEN, call skipped) | state=OPEN
  remote service was called 3 times (calls 4-5 never reached it)
  ...5000 ms later (HALF_OPEN trial call)
  call 6: cached price (call failed) | state=OPEN
  call 7: OK | state=CLOSED

3) Rate limiter: capacity 3, refill 2 tokens/second
  5 requests at once : 200 200 200 429 429
  3 requests 1 s later: 200 200 429

4) Bulkhead: max 2 concurrent calls to the slow payment service
  req1=accepted, req2=accepted, req3=rejected
  after one finishes: req4=accepted
*/
