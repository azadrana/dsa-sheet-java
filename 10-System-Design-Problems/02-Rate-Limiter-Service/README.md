# 02 · Distributed Rate Limiter

Algorithms (with runnable comparison): [09 · Rate Limiting](../../09-System-Design-Basics/07-Rate-Limiting/)

## 1. Requirements
**Functional**
- Limit requests per client (user id / API key / IP) per rule, e.g. `/login`: 5/min per IP, `/api`: 1000/min per API key.
- Reject with **429** + `Retry-After` and `X-RateLimit-Limit/Remaining/Reset` headers.
- Rules configurable without redeploys.

**Non-functional**
- Adds < 5 ms latency, works across many API servers (distributed), highly available, accurate enough.

## 2. Estimation
- 1 M active clients, ~50 bytes per counter → ~50 MB per rule. Fits in memory (Redis).
- 100k requests/s → 100k Redis ops/s → a small Redis cluster.

## 3. Where it runs
```mermaid
flowchart LR
    C[Clients] --> GW[API Gateway<br/>rate limit filter]
    GW -- allowed --> S[Backend services]
    GW -- 429 --> C
    GW <--> R[(Redis Cluster<br/>counters / buckets)]
    CFG[(Rules config<br/>DB / config service)] -. cached, refreshed .-> GW
```
At the **gateway/middleware** (central place, protects everything) plus service-level limits where needed.

## 4. Algorithm choice
- **Token bucket** (bursty-friendly, 2 numbers per key: tokens + last refill time) or **sliding window counter** (smooth, 2 counters per key).
- Avoid the fixed window for strict limits (2× burst at edges).

## 5. Atomicity across servers
Two servers reading and updating the same counter at once can both allow → a race condition. Make each check **atomic in Redis**:
```lua
-- token bucket in one Lua script (runs atomically in Redis)
local tokens, ts = unpack(redis.call('HMGET', KEYS[1], 'tokens', 'ts'))
tokens = tonumber(tokens) or capacity
tokens = math.min(capacity, tokens + (now - (tonumber(ts) or now)) * rate)
local allowed = tokens >= 1
if allowed then tokens = tokens - 1 end
redis.call('HSET', KEYS[1], 'tokens', tokens, 'ts', now)
redis.call('PEXPIRE', KEYS[1], ttl)
return allowed
```
Simple fixed window: `INCR rate:{key}:{minute}` + `EXPIRE` (atomic INCR).

## 6. Deep dives
- **Performance**: one Redis round trip per request; pipeline; shard keys across a Redis Cluster; local in-memory pre-check for very hot clients.
- **Failure**: Redis down → **fail open** (allow; protect availability) for normal APIs, **fail closed** for login/OTP/payments (security).
- **Multi-region**: per-region limits (limit / regions) or async sync of counters. Exact global limits are expensive.
- **Clock**: use Redis server time (`TIME`) for consistency.
- **Rules**: stored in a DB, pushed/cached at gateways; hierarchical (per user, per tenant, global).
- **Client experience**: headers + exponential backoff on the client side.

## Quick revision
Gateway filter + Redis atomic Lua (token bucket / sliding window) + rules cache + 429 headers. Fail open vs closed by API sensitivity.
