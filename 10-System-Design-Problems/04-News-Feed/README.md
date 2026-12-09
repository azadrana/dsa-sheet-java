# 04 · News Feed (Twitter / Instagram-like)

Core algorithm demo: [`FeedFanoutDemo.java`](FeedFanoutDemo.java) (push vs pull vs hybrid, celebrity problem)

## 1. Requirements
**Functional**: post (text/media), follow users, home timeline of followees' posts (newest or ranked), like/comment counts.
**Non-functional**: timeline load < 200 ms, highly available, eventual consistency is fine (a post may appear a few seconds late), **read heavy**.

## 2. Estimation
- 200 M DAU; 2 posts/day → 400 M posts/day ≈ 5k writes/s. 20 timeline loads/day → 4 B reads/day ≈ **46k reads/s**.
- Average 200 followers; some celebrities have 100 M+.

## 3. API
```
POST /api/v1/posts                 { text, mediaIds[] }
GET  /api/v1/feed?cursor=<id>&limit=20
POST /api/v1/users/{id}/follow
```

## 4. Feed generation: the core decision
| | Fan-out on write (push) | Fan-out on read (pull) |
|---|---|---|
| On post | write the post id into every follower's feed cache | just store the post |
| On read | read precomputed list (fast) | fetch followees' recent posts and merge (slow) |
| Problem | **celebrities**: 100 M cache writes per post; wasted for inactive users | slow reads for users following many accounts |

**Hybrid (used in practice)**: push for normal authors; for **celebrities**, don't push. Pull their recent posts at read time and merge (the demo shows 4 writes instead of 14).
Also skip pushing to inactive users (build their feed on demand).

## 5. High-level design
```mermaid
flowchart LR
    U[Client] --> GW[API Gateway]
    GW --> PS[Post Service] --> PDB[(Posts DB)]
    PS -->|PostCreated| K[(Kafka)]
    K --> FO[Fan-out workers]
    FO --> GS[Graph Service<br/>followers] 
    FO --> FC[(Feed cache<br/>Redis list per user)]
    GW --> FS[Feed Service]
    FS --> FC
    FS -->|celebrity posts| PDB
    FS --> HY[Hydration: post details,<br/>user info, counts] 
    PS --> M[(Media: object storage + CDN)]
```

## 6. Data model
```
posts(post_id Snowflake PK, author_id, text, media_urls, created_at)
follows(follower_id, followee_id)        -- graph store or sharded SQL, both directions indexed
feed:{user_id} → Redis list of the latest ~800 post ids
```

## 7. Deep dives
- **Feed read**: get post ids from the cache (+ celebrity pulls) → merge → **hydrate** (batch get post bodies, authors, like counts from caches) → return with a **cursor** (last post id) for pagination.
- **Ranking**: instead of reverse-chronological, score candidates with an ML model (engagement, affinity, freshness). Candidate generation → ranking → filtering.
- **Counts** (likes): don't update a row on every like. Use Redis counters + async batch persistence.
- **Media**: upload to object storage, serve via CDN, multiple resolutions.
- **Consistency**: eventual; the author sees their own post immediately (read-your-writes by inserting into their own feed synchronously).
- **Deletes/unfollows**: filter at read time and clean caches lazily.

## Quick revision
Hybrid fan-out (push normal users, pull celebrities) + Redis feed lists of post ids + hydration + cursor pagination + Kafka for async fan-out + CDN for media.
