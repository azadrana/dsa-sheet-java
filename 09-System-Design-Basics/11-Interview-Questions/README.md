# 11 · System Design Basics: Interview Questions (50)

Short answers for revision. The lesson number is in brackets.

## Approach and scaling
1. **How do you start a system design interview?** Clarify functional and non-functional requirements, then estimate scale, before drawing anything. [01]
2. **Functional vs non-functional requirements?** What the system does vs how well (scale, latency, availability, consistency). [01]
3. **1 million requests per day is how many QPS?** ~12 (1 day ≈ 10^5 s). Peak 2–3×. [01]
4. **99.99% availability means?** ~52 minutes downtime per year. [01]
5. **Vertical vs horizontal scaling?** Bigger machine vs more machines (needs stateless services + LB). [02]
6. **Why stateless services?** Any instance can serve any request, which enables horizontal scaling and easy failover. [02]
7. **L4 vs L7 load balancer?** TCP-level (fast, content-blind) vs HTTP-level (path routing, SSL termination, cookies). [02]
8. **Load balancing algorithms?** Round robin, weighted, least connections, IP/consistent hash, power of two choices. [02]
9. **Single point of failure: how to avoid it?** Redundancy at every layer (multiple LBs/instances/AZs, DB replicas), health checks, failover. [02]
10. **What is autoscaling?** Automatically adding/removing instances based on metrics. [02]

## Caching and data
11. **Cache-aside vs write-through vs write-behind?** App loads on miss vs write cache + DB together vs write cache now, DB later (risk of loss). [03]
12. **Cache eviction policies?** LRU, LFU, FIFO, TTL. [03]
13. **How to keep the cache consistent?** Update the DB then delete the cache key; TTL as a safety net; events for cross-service invalidation. [03]
14. **Cache stampede?** Many requests rebuild an expired hot key at once → single-flight locking, early refresh, TTL jitter. [03]
15. **Cache penetration?** Lookups for non-existent keys always hit the DB → cache nulls, Bloom filter. [03]
16. **What is a CDN?** Edge servers caching static/media content near users. [03]
17. **SQL vs NoSQL: how to choose?** ACID/relations/ad-hoc queries → SQL; huge scale/simple access patterns/flexible schema → NoSQL. [04]
18. **Types of NoSQL?** Key-value, document, wide-column, graph (plus search, time-series). [04]
19. **Replication types?** Leader–follower, multi-leader, leaderless (quorum). [04]
20. **Replication lag problem?** Followers serve stale data → read-your-writes from the leader, monotonic reads. [04]
21. **What is sharding?** Splitting data across nodes by a shard key (range, hash, consistent hash, directory, geo). [04]
22. **Good shard key?** High cardinality, even distribution, matches the main access pattern, avoids hot spots. [04]
23. **Consistent hashing?** Ring of nodes and keys; adding a node moves only ~1/N keys; virtual nodes balance load. [04/08]
24. **Problems with sharding?** Cross-shard joins/transactions, re-sharding, hot keys, global ids. [04]
25. **Denormalization in system design?** Duplicate data to avoid joins for read-heavy workloads; keep copies in sync. [04]

## Consistency
26. **CAP theorem?** During a network partition, choose consistency or availability. [05]
27. **CP vs AP examples?** CP: ZooKeeper/etcd, payments. AP: Cassandra/DynamoDB, feeds/likes. [05]
28. **PACELC?** Else (no partition), trade latency vs consistency. [05]
29. **Strong vs eventual consistency?** Latest write always visible vs replicas converge over time. [05]
30. **Quorum R + W > N?** Read and write sets overlap, so reads see the latest write. [05]
31. **ACID vs BASE?** Transactions/correctness vs basically available, soft state, eventually consistent. [05]
32. **How are conflicts resolved in AP systems?** Last-write-wins, vector clocks, CRDTs. [05]

## Networking and APIs
33. **What happens when you type a URL?** DNS → TCP → TLS → HTTP → LB → server → response → render. [06]
34. **TCP vs UDP?** Reliable, ordered, connection vs fast, connectionless, no guarantees. [06]
35. **Long polling vs SSE vs WebSocket?** Held request vs one-way server stream vs full-duplex connection. [06]
36. **REST vs GraphQL vs gRPC?** Resources over HTTP vs client-selected fields vs fast binary RPC. [06]
37. **Idempotent HTTP methods?** GET, PUT, DELETE (and HEAD, OPTIONS). POST is not. [06]
38. **Offset vs cursor pagination?** Page numbers (slow deep pages, unstable with inserts) vs "after this id" (fast, stable). [06]
39. **API versioning?** URI `/v1`, header, or media type; prefer additive changes. [06]

## Rate limiting and building blocks
40. **Rate limiting algorithms?** Fixed window, sliding log, sliding counter, token bucket, leaky bucket. [07]
41. **Token bucket vs leaky bucket?** Token bucket allows bursts up to capacity; leaky bucket outputs at a constant rate. [07]
42. **Distributed rate limiting?** Shared counters in Redis with atomic INCR/Lua; return 429 with Retry-After. [07]
43. **How to generate unique ids at scale?** Snowflake (time + machine + sequence), UUIDv7/ULID, id ranges. [08]
44. **What is a Bloom filter?** Probabilistic set: "definitely not" or "maybe" present, very little memory. [08]
45. **Leader election?** Consensus (Raft/Paxos) via etcd/ZooKeeper; majority quorum of 2f + 1 nodes. [08]
46. **Distributed lock?** Redis SET NX PX or ZooKeeper/etcd lease, with fencing tokens. [08]
47. **Split brain?** Two nodes think they're leader after a partition → majority quorum + fencing. [08]

## LLD
48. **How do you approach an LLD question?** Requirements → entities → behaviors → class diagram → patterns → code → concurrency. [09]
49. **Which patterns come up most in LLD?** Strategy, State, Observer, Factory/Builder, Singleton, Chain of Responsibility. [09]
50. **How do you prevent double booking?** Atomic conditional update / unique constraint / `SELECT FOR UPDATE` / Redis SET NX with TTL; all-or-nothing for multiple seats. [10]
