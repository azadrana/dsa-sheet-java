# 10 · System Design Problems (real-world designs with solutions)

Complete designs of famous systems using the building blocks from [09-System-Design-Basics](../09-System-Design-Basics/).
Every design follows the same structure, so you can practice the interview format:

> **Requirements → Estimation → API → Data model → High-level diagram → Deep dives → Trade-offs → Quick revision**

| # | System | Key concepts | Demo |
|---|---|---|---|
| 01 | [URL Shortener](01-URL-Shortener/) | Base62, id ranges, caching, 301 vs 302, async analytics | [UrlShortenerCore](01-URL-Shortener/UrlShortenerCore.java) |
| 02 | [Rate Limiter Service](02-Rate-Limiter-Service/) | token bucket in Redis + Lua, gateway, fail open/closed | [algorithms](../09-System-Design-Basics/07-Rate-Limiting/RateLimiterAlgorithms.java) |
| 03 | [Chat System](03-Chat-System/) | WebSocket gateways, session registry, ordering, receipts, presence | – |
| 04 | [News Feed](04-News-Feed/) | fan-out on write/read/hybrid, celebrity problem, ranking | [FeedFanoutDemo](04-News-Feed/FeedFanoutDemo.java) |
| 05 | [Video Streaming](05-Video-Streaming/) | chunked upload, transcoding pipeline, HLS/DASH, CDN | – |
| 06 | [Ride Sharing](06-Ride-Sharing/) | geohash/H3, location ingestion, matching, trip state machine | [GeohashNearbyDemo](06-Ride-Sharing/GeohashNearbyDemo.java) |
| 07 | [Notification System](07-Notification-System/) | channel queues, priorities, retries/DLQ, preferences, dedupe | – |
| 08 | [Typeahead](08-Typeahead-Autocomplete/) | trie with top-K, offline build, trending, edge caching | [TypeaheadTrie](08-Typeahead-Autocomplete/TypeaheadTrie.java) |
| 09 | [Web Crawler](09-Web-Crawler/) | URL frontier, politeness, Bloom filter, SimHash | – |
| 10 | [Payment System](10-Payment-System/) | idempotency, state machine, double-entry ledger, reconciliation | – |
| 11 | [Ticket Booking / Flash Sale](11-Ticket-Booking-Flash-Sale/) | waiting room, atomic holds, unique constraints, spikes | – |
| 12 | [File Storage & Sync](12-File-Storage-Sync/) | chunking, content hashing, delta sync, dedupe, conflicts | – |

## How to practice
1. Read only the **Requirements** of a problem and design it yourself on paper for 30–40 minutes.
2. Compare with the solution: what did you miss? (estimation, a bottleneck, a failure case?)
3. Revise with the **Quick revision** line at the bottom of each design.
4. Explain it out loud as if in an interview.

## Patterns that repeat everywhere
| Problem shape | Reach for |
|---|---|
| Read heavy | cache (Redis) + CDN + read replicas |
| Write heavy / huge data | sharding, wide-column store (Cassandra), batching, queues |
| Spiky traffic | queues, autoscaling, rate limiting, waiting room |
| Real-time push | WebSocket/SSE + session registry |
| Exactly-once money/booking | idempotency keys + DB unique constraints + state machines |
| Cross-service workflow | events (Kafka) + outbox + saga |
| Search / prefix / geo | inverted index, trie, geohash/quadtree |
| Big files / media | object storage + pre-signed URLs + CDN + chunking |
