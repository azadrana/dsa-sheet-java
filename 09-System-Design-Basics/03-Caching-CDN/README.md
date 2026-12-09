# 03 · Caching and CDN

Demo: [`CacheDemo.java`](CacheDemo.java) (LRU eviction, cache-aside, TTL, invalidation)

## Why cache?
Memory reads take ~100 ns vs a DB query of ~1–10 ms. A cache stores **frequently read data** close to where it's needed, reducing latency and DB load.

> Real-life example: keeping your most used books on your desk instead of walking to the library every time.

## Where caches live
Browser → **CDN** → load balancer → **application (in-process, e.g. Caffeine)** → **distributed cache (Redis/Memcached)** → database (buffer pool).

## Caching strategies
| Strategy | Read / write flow | Pros | Cons |
|---|---|---|---|
| **Cache-aside** (lazy loading), most common | app reads cache → miss → read DB → put in cache | only caches what's used; cache failure isn't fatal | first read slow; stale data possible |
| **Read-through** | cache itself loads from DB on miss | simpler app code | cache library must know the DB |
| **Write-through** | write to cache **and** DB synchronously | cache always fresh | slower writes; caches unread data |
| **Write-behind (write-back)** | write to cache, DB updated **later** in batches | very fast writes | **data loss** if the cache dies |
| **Write-around** | write to DB only; cache filled on read | avoids caching write-once data | first read is a miss |

## Eviction policies
| Policy | Evicts | Note |
|---|---|---|
| **LRU** | least recently used | default choice (`LinkedHashMap` access order, demo) |
| LFU | least frequently used | good for stable popularity |
| FIFO | oldest inserted | simple |
| TTL | entries older than X | always set a TTL to bound staleness |

## Cache invalidation (the hard part)
- On update: **write DB, then delete the cache key** (next read reloads). Deleting is safer than updating the cache (avoids race-condition ordering issues).
- TTL as a safety net.
- Events (CDC/Kafka) to invalidate across services.

## Classic problems
| Problem | What happens | Fix |
|---|---|---|
| **Cache stampede / thundering herd** | a hot key expires and 10,000 requests hit the DB at once | lock/single-flight (one request rebuilds), early refresh, staggered TTL |
| **Cache penetration** | requests for keys that don't exist always miss | cache "null" results briefly, **Bloom filter** |
| **Cache avalanche** | many keys expire at the same time | random jitter on TTLs, multi-level cache |
| **Hot key** | one key (celebrity) overloads one cache node | replicate the key, local in-process cache |

## Redis in one minute
In-memory key-value store with rich types: strings, hashes, lists, sets, **sorted sets** (leaderboards), streams, geo, HyperLogLog.
Features: TTL, pub/sub, Lua scripts, transactions, persistence (RDB snapshots / AOF log), replication + Sentinel (failover), **Redis Cluster** (sharding over 16,384 hash slots).
Uses: cache, sessions, rate limiting, distributed locks, leaderboards, queues.

## CDN (Content Delivery Network)
Servers at **edge locations** around the world cache static content (images, video, JS/CSS) close to users.
- **Pull CDN**: edge fetches from origin on first request (common).
- **Push CDN**: you upload content to the CDN ahead of time.
- Cache control with HTTP headers (`Cache-Control: max-age`, `ETag`); invalidate by versioned file names (`app.3f9a.js`).
Examples: CloudFront, Cloudflare, Akamai.

## Quick revision
- Cache-aside + TTL + delete-on-write is the default.
- LRU eviction. Write-behind is fast but can lose data.
- Stampede → single-flight; penetration → Bloom filter / cache null; avalanche → TTL jitter.
- CDN for static/media content at the edge.
