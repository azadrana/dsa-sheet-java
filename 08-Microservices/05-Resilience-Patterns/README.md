# 05 · Resilience Patterns

Demo: [`ResiliencePatterns.java`](ResiliencePatterns.java) (retry with backoff, circuit breaker, token bucket rate limiter, bulkhead, fallback)

In a distributed system **something is always failing**: slow networks, restarting pods, overloaded databases.
Without protection, one slow service makes its callers' threads wait, and then their callers... → **cascading failure**.

> Real-life example: a home electrical circuit breaker. When there's a short circuit, it trips and cuts the line, so the whole house doesn't burn. After fixing, you switch it back on.

## The patterns
| Pattern | Problem it solves | Key settings |
|---|---|---|
| **Timeout** | waiting forever on a slow call | connect + read timeout (always set!) |
| **Retry** | transient failures (blip, 503) | max attempts, **exponential backoff + jitter**, only **idempotent** operations |
| **Circuit breaker** | calling a service that's down keeps wasting resources | failure-rate threshold, open duration, half-open trial calls |
| **Fallback** | what to return when the call fails | cached value, default, "try later" message |
| **Bulkhead** | one slow dependency uses all threads | max concurrent calls / separate thread pool per dependency |
| **Rate limiter** | too many requests overload a service | requests per period (token bucket / sliding window) → HTTP 429 |

### Circuit breaker states
```
        failures ≥ threshold
CLOSED ───────────────────────► OPEN  (fail fast, return fallback)
  ▲                              │
  │ trial call succeeds          │ wait duration passes
  │                              ▼
  └─────────────────────── HALF_OPEN (let a few trial calls through)
          trial call fails → back to OPEN
```

### Retry + backoff + jitter
Delays 100 ms → 200 ms → 400 ms (doubling) plus random jitter, so thousands of clients don't retry at the same moment (**thundering herd**).
**Don't retry** non-idempotent operations (payments) without an **idempotency key**, or 4xx errors (the request itself is wrong).
Retry inside a circuit breaker; the breaker stops retries from hammering a dead service.

## Resilience4j with Spring Boot
```java
@Service
class PricingClient {
    @CircuitBreaker(name = "pricing", fallbackMethod = "cachedPrice")
    @Retry(name = "pricing")
    @TimeLimiter(name = "pricing")                     // for async (CompletableFuture) calls
    public CompletableFuture<Price> price(String sku) { ... }

    CompletableFuture<Price> cachedPrice(String sku, Throwable t) { return CompletableFuture.completedFuture(cache.get(sku)); }
}
```
```yaml
resilience4j:
  circuitbreaker:
    instances:
      pricing:
        sliding-window-size: 10
        failure-rate-threshold: 50          # % of failures in the window that opens the circuit
        wait-duration-in-open-state: 10s
        permitted-number-of-calls-in-half-open-state: 3
  retry:
    instances:
      pricing:
        max-attempts: 3
        wait-duration: 200ms
        enable-exponential-backoff: true
```
Order of decorators (outside → inside): Retry → CircuitBreaker → RateLimiter → TimeLimiter → Bulkhead → call.

## Idempotency key
The client sends `Idempotency-Key: <uuid>` with a POST. The server stores key → response; a retried request with the same key returns the stored response instead of charging twice.

## Other good practices
- **Graceful degradation**: show the product page without recommendations if that service is down.
- **Health checks**: liveness (restart me) vs readiness (don't send me traffic yet).
- **Load shedding**: reject early when overloaded.
- **Chaos engineering**: kill instances on purpose in test/prod to prove resilience (Chaos Monkey).

## Quick revision
- Always timeouts. Retry only idempotent calls, with backoff + jitter.
- Circuit breaker: CLOSED → OPEN (fail fast) → HALF_OPEN (trial) → CLOSED.
- Bulkhead isolates thread pools; rate limiter returns 429; fallback degrades gracefully.
- Resilience4j annotations + YAML config in Spring Boot.
