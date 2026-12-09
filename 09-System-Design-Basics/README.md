# 09 · System Design Basics (HLD + LLD)

The building blocks you combine to design any large system, plus how to solve LLD (object-oriented design) rounds in Java.
Runnable Java demos show each core algorithm working.

## Part A: High-Level Design building blocks
| # | Lesson | Topics | Demo |
|---|---|---|---|
| 01 | [Approach & estimation](01-How-To-Approach-Estimation/) | interview framework, latency numbers, nines, back-of-the-envelope math | – |
| 02 | [Scalability & load balancing](02-Scalability-Load-Balancing/) | vertical vs horizontal, stateless, L4/L7, algorithms | [LoadBalancerAlgorithms](02-Scalability-Load-Balancing/LoadBalancerAlgorithms.java) |
| 03 | [Caching & CDN](03-Caching-CDN/) | strategies, eviction, invalidation, stampede, Redis, CDN | [CacheDemo](03-Caching-CDN/CacheDemo.java) |
| 04 | [Databases, replication, sharding](04-Databases-Replication-Sharding/) | SQL vs NoSQL, replication, sharding, shard keys | [ConsistentHashingDemo](04-Databases-Replication-Sharding/ConsistentHashingDemo.java) |
| 05 | [CAP & consistency](05-CAP-Consistency/) | CAP, PACELC, consistency models, quorums, conflicts | – |
| 06 | [Networking & API design](06-Networking-Protocols-API-Design/) | URL flow, TCP/UDP, HTTP, WebSocket/SSE, REST design | – |
| 07 | [Rate limiting](07-Rate-Limiting/) | 5 algorithms compared, distributed limiting | [RateLimiterAlgorithms](07-Rate-Limiting/RateLimiterAlgorithms.java) |
| 08 | [Distributed building blocks](08-Distributed-Building-Blocks/) | unique ids, Bloom filter, consensus, locks, gossip | [BuildingBlocksDemo](08-Distributed-Building-Blocks/BuildingBlocksDemo.java) |

## Part B: Low-Level Design
| # | Lesson | Topics |
|---|---|---|
| 09 | [LLD approach](09-LLD-Approach/) | steps, SOLID in practice, pattern cheat sheet, UML |
| 10 | [LLD problems](10-LLD-Problems/) | Parking Lot, Elevator, Vending Machine, Splitwise, Movie Booking, Library (full Java code) |
| 11 | [Interview questions](11-Interview-Questions/) | 50 short Q&A |

Next: apply all of this to full real-world designs in [10-System-Design-Problems](../10-System-Design-Problems/).

## Run the demos
```bash
bash run-all.sh 09-System-Design-Basics       # from the repo root
```

## 1-minute revision
- Framework: requirements → estimates → API → data → diagram → deep dive → trade-offs.
- Scale out stateless services behind LBs; cache (cache-aside + TTL); CDN for static.
- Replicas for reads, sharding (consistent hashing) for writes; shard last.
- CAP: CP for money, AP for feeds; R + W > N.
- Token bucket in Redis for rate limits; Snowflake ids; Bloom filters; Raft/etcd for leaders.
- LLD: entities → class diagram → Strategy/State/Observer → code → concurrency.
