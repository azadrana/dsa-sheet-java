# 01 · URL Shortener (TinyURL / Bitly-like)

Core algorithm demo: [`UrlShortenerCore.java`](UrlShortenerCore.java) (Base62, dedupe, custom alias, expiry, 404/410)

## 1. Requirements
**Functional**
- Long URL → short URL (`sho.rt/15FTGg`); redirect short → long.
- Optional custom alias and expiry. Basic click analytics.

**Non-functional**
- Very **read heavy** (redirects ≫ creations), redirect latency < 50 ms, high availability (a broken link is visible to everyone).
- Short codes not easily guessable; links never collide.

## 2. Estimation
- 100 M new URLs/month → ~40 writes/s (peak ~100).
- Read:write = 100:1 → ~4,000 redirects/s (peak ~10k).
- 5 years: 100 M × 12 × 5 = **6 B links** × ~500 bytes ≈ **3 TB**.
- Code length: 62^6 ≈ 57 B > 6 B → **6–7 Base62 characters** are enough.

## 3. API
```
POST /api/v1/urls        { "longUrl": "...", "alias": "diwali"?, "expiresAt": "..."? }  → 201 { "shortUrl": "https://sho.rt/15FTGg" }
GET  /{code}             → 302 Location: <longUrl>   (404 unknown, 410 expired)
GET  /api/v1/urls/{code}/stats → clicks by day/country
```
**301 vs 302**: 301 (permanent) is cached by browsers → less load but you lose click analytics. **302** keeps every click visible.

## 4. Data model
```
urls(code PK, long_url, user_id, created_at, expires_at)      -- key-value access pattern
clicks(code, ts, country, referrer, device)                  -- append-only, analytics store
```
Access is a pure key lookup by `code` → a key-value / wide-column store (DynamoDB, Cassandra) or sharded SQL all work.

## 5. High-level design
```mermaid
flowchart LR
    U[User / Browser] --> LB[Load Balancer]
    LB --> W[URL Service]
    W -->|get id range| IDS[ID Generator<br/>counter ranges / Snowflake]
    W --> C[(Redis cache<br/>code → longUrl)]
    W --> DB[(URL DB<br/>sharded by code)]
    W -->|click event| K[(Kafka)]
    K --> A[Analytics workers] --> OLAP[(Analytics store)]
```

## 6. Deep dives
### Generating the short code
| Option | How | Pros / cons |
|---|---|---|
| Hash (MD5/SHA) of the URL, take 7 chars | deterministic | collisions → check + retry; same URL → same code |
| **Counter + Base62** | unique id → Base62 | no collisions, short; sequential ids are guessable → start high, shuffle bits, or use Snowflake |
| Pre-generated keys (Key Generation Service) | offline random 7-char keys, servers take batches | fast, no collisions; KGS must not hand out the same key twice |

Recommended: each app server reserves a **range of ids** (e.g. 1,000,000 at a time) from a counter (ZooKeeper/DB/Redis INCRBY) → no coordination per request, then Base62.

### Redirect path (the hot path)
Cache → DB fallback. 20% of links get 80% of clicks → an LRU cache in Redis gives a high hit ratio. A CDN/edge can even serve popular redirects.

### Analytics
Never slow down the redirect: publish a click event to Kafka **asynchronously**, aggregate in stream processors (counts per code/day/country).

### Other points
- Expired links: lazy check on read + a periodic cleanup job.
- Abuse: rate limit creation, scan URLs against malware/phishing lists.
- Custom alias: unique check via the primary key (conditional insert).

## 7. Trade-offs and bottlenecks
- Hot links → cache + CDN. DB growth → shard by `code` (hash).
- Dedupe of the same long URL costs an extra index (`long_url → code`); skip it if not required.

## Quick revision
Read heavy → cache. Unique id (ranges/Snowflake) → Base62 (7 chars). 302 for analytics. Click events async via Kafka. KV store sharded by code.
