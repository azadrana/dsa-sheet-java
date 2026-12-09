# 07 · Rate Limiting

Demo: [`RateLimiterAlgorithms.java`](RateLimiterAlgorithms.java). All five algorithms run on the same burst of requests, so you can compare their decisions.

## Why
Protect services from abuse and overload (DDoS, buggy clients, scraping), ensure fair use between customers, and control cost (paid APIs).
Respond with **HTTP 429 Too Many Requests** + `Retry-After` / `X-RateLimit-Remaining` headers.

## Algorithms
| Algorithm | How it works | Pros | Cons |
|---|---|---|---|
| **Fixed window** | counter per window (e.g. per minute) | simplest, tiny memory | **burst at edges**: up to 2× the limit around the boundary (demo: 6 requests in 110 ms) |
| **Sliding window log** | store each request timestamp; count those in the last window | exact | memory grows with request count |
| **Sliding window counter** | `previous_count × overlap% + current_count` | cheap, smooth | approximation (demo: lets one extra through) |
| **Token bucket** | bucket of N tokens refilled at rate r; each request takes one | allows short bursts, steady average; **most popular** (AWS, Stripe) | two parameters to tune |
| **Leaky bucket** | requests enter a queue that drains at a fixed rate | perfectly smooth output | bursts are queued/dropped; adds latency |

## Distributed rate limiting
With 10 API servers, each local counter only sees 1/10 of the traffic. Options:
1. **Central store (Redis)**: `INCR key` + `EXPIRE` (fixed window) or a **Lua script** for an atomic token bucket / sliding window. Most common.
2. Sticky routing (same user → same server) + local limits.
3. Local limits with periodic sync (approximate, fast).

```
key   = rate:{userId}:{currentMinute}
count = INCR key            -- atomic
if count == 1: EXPIRE key 60
if count > LIMIT: return 429
```

## Where to put it
API gateway / edge (NGINX, Envoy, Kong, AWS API Gateway, Cloudflare) for global limits; inside services for per-feature limits.
Limit by user id, API key, IP (careful with shared IPs/NAT), or endpoint.

## Design: rate limiter service (interview)
- Rules config: `{ endpoint: /login, limit: 5, window: 1m, key: ip }` cached in each limiter.
- Fast path in memory + Redis counters; fail **open** (allow) if Redis is down for non-critical APIs, fail **closed** for security-sensitive ones like login.
- Return headers so clients can back off.
Full design: [10-System-Design-Problems](../../10-System-Design-Problems/).

## Quick revision
- Fixed window (edge bursts), sliding log (exact, memory), sliding counter (approx, cheap), token bucket (bursts + average, most used), leaky bucket (smooth).
- Distributed: Redis INCR/Lua for atomic counters.
- 429 + Retry-After.
