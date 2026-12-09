# 08 · Distributed Building Blocks

Demo: [`BuildingBlocksDemo.java`](BuildingBlocksDemo.java) (Snowflake ids, Bloom filter, quorum reads)

## Unique ID generation
| Approach | Pros | Cons |
|---|---|---|
| DB auto-increment | simple, ordered | single point of failure, bottleneck, leaks counts |
| **UUID v4** (random 128-bit) | no coordination | large, not sortable → slow B-tree inserts |
| UUID v7 / ULID | time-ordered + random | 128-bit |
| **Snowflake** (64-bit) | `41 bits time + 10 bits machine + 12 bits sequence`; sortable, ~4M ids/s per machine | needs unique machine ids, clock skew care |
| Ticket server / ranges | DB hands out blocks of ids (1–1000 to server A) | coordination per block |

## Bloom filter
A bit array + k hash functions. **"Definitely not in the set"** or **"probably in the set"** (false positives possible, no false negatives).
Tiny memory: ~10 bits per item for 1% false positives.
Uses: avoid DB lookups for non-existing keys (cache penetration), "username taken?", Cassandra/HBase SSTable lookups, malicious URL lists, "already recommended?".

## Consistent hashing
See [04](../04-Databases-Replication-Sharding/ConsistentHashingDemo.java): servers and keys placed on a ring; key → next server clockwise; **virtual nodes** for even spread. Adding/removing a node moves only ~1/N of the keys. Used by DynamoDB, Cassandra, CDNs, memcached clients.

## Quorum
N replicas, W write acks, R read replies; **R + W > N** → overlap → latest value seen. Use **version numbers** to pick the newest reply.

## Leader election and consensus
Many systems need exactly one leader (one scheduler, one DB primary, one Kafka controller).
- **Consensus algorithms**: **Raft** (understandable: leader, terms, log replication, majority votes) and Paxos.
- Tools: **ZooKeeper**, **etcd** (Kubernetes uses etcd), Consul.
- Majority (quorum) needed → a cluster of **2f + 1** nodes tolerates **f** failures (3 nodes tolerate 1, 5 tolerate 2).
- **Split brain**: two leaders after a partition → prevented by majority voting + fencing tokens.

## Distributed lock
Ensure only one worker does something (process a payment, run a cron job).
- Redis `SET lock:job123 owner NX PX 30000` (set if absent with expiry), release only if you're the owner (Lua check-and-delete).
- ZooKeeper/etcd ephemeral nodes / leases (stronger guarantees).
- Use **fencing tokens** (increasing numbers) so a paused "old" lock holder can't overwrite newer work.

## Heartbeats and failure detection
Nodes send "I'm alive" every few seconds; missing several → considered dead (ServiceDiscoveryDemo in [Microservices 04](../../08-Microservices/04-API-Gateway-Discovery-Config/)). **Gossip protocols** spread membership info peer-to-peer (Cassandra).

## Other blocks worth knowing
| Block | One-liner |
|---|---|
| Write-ahead log (WAL) | append changes to a log before applying, for durability and replication |
| LSM tree | write-optimized storage (memtable → sorted SSTables + compaction): Cassandra, RocksDB |
| B+ tree | read-optimized storage/index: most SQL databases |
| Merkle tree | compare replicas quickly by hashing ranges (anti-entropy) |
| Geohash / quadtree | spatial indexing for "nearby" queries |
| HyperLogLog | count unique items approximately with ~12 KB |
| Count-min sketch | approximate frequencies (top-K, trending) |
| Idempotency key | safe retries for non-idempotent operations |

## Quick revision
- IDs: Snowflake (time + machine + sequence) or UUIDv7.
- Bloom filter: "definitely not" / "maybe"; saves lookups.
- Consensus (Raft) with 2f + 1 nodes; etcd/ZooKeeper for leader election and locks.
- Distributed lock with expiry + fencing token.
