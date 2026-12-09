# 04 · Databases: SQL vs NoSQL, Replication, Sharding

Demo: [`ConsistentHashingDemo.java`](ConsistentHashingDemo.java) (modulo moves ~75% of keys when adding a server, consistent hashing ~21%)
Deep SQL: [07-SQL section](../../07-SQL/)

## SQL vs NoSQL
| | SQL (relational) | NoSQL |
|---|---|---|
| Model | tables, fixed schema, joins | key-value, document, wide-column, graph |
| Transactions | ACID | often BASE (eventual), some offer ACID per document/partition |
| Scaling | vertical + read replicas; sharding is manual | built for horizontal scaling |
| Query | powerful SQL, ad-hoc queries | query by key / limited patterns, design for access patterns |
| Examples | PostgreSQL, MySQL, Oracle | Redis, DynamoDB, MongoDB, Cassandra, Neo4j |

### NoSQL types
| Type | Good for | Examples |
|---|---|---|
| Key-value | cache, sessions, carts | Redis, DynamoDB |
| Document (JSON) | flexible schemas, catalogs, user profiles | MongoDB, Couchbase |
| Wide-column | huge write volume, time series, messages | Cassandra, HBase, ScyllaDB |
| Graph | relationships: social graph, recommendations, fraud | Neo4j, Neptune |
| Search | full-text search | Elasticsearch, OpenSearch |
| Time-series | metrics, IoT | InfluxDB, TimescaleDB |

**Choose SQL** when you need transactions, relations and flexible queries (payments, orders, inventory).
**Choose NoSQL** for massive scale with simple access patterns, flexible schema, or special data shapes. Many systems use both (**polyglot persistence**).

## Replication: copies of the data on several nodes
| Model | How | Pros / cons |
|---|---|---|
| **Leader–follower** (primary–replica) | writes to the leader, replicated to followers; reads from followers | scales reads; replication lag → stale reads; failover needed |
| **Multi-leader** | several nodes accept writes (multi-region) | write locally everywhere; **conflicts** to resolve |
| **Leaderless** (Dynamo-style) | write/read to several nodes with **quorums** (R + W > N) | highly available; needs read repair / anti-entropy |

**Sync vs async replication**: sync = no data loss but slower writes; async = fast but the latest writes can be lost on failover. Common: semi-sync (at least one replica confirms).

**Read-your-own-writes**: after a user updates their profile, read it from the leader (or wait for the replica to catch up).

## Sharding (partitioning): split data across nodes
| Strategy | How | Problem |
|---|---|---|
| **Range** | user_id 1–1M → shard 1... | hot spots (new ids all go to the last shard) |
| **Hash** | hash(key) % N | adding a shard moves almost all keys (demo: ~75%) |
| **Consistent hashing** | ring + virtual nodes | adding a node moves only ~1/N keys (demo: ~21%) |
| **Directory / lookup** | a service maps key → shard | flexible; the lookup service is an extra dependency |
| **Geo** | by region | data locality, legal requirements |

### Choosing a shard key
High cardinality, even distribution, and matches the main query (e.g. `user_id` for a user's data).
Avoid keys that create **hot partitions** (celebrity user, current date).

### Sharding pains
Cross-shard joins and transactions, re-sharding, hot keys, global unique ids (→ Snowflake, lesson 08), more operational work. **Shard only when needed** (after caching, replicas, vertical scaling).

## Indexes in distributed DBs
Local secondary index (per shard, query hits all shards) vs global secondary index (partitioned by the indexed column, updated asynchronously).

## Quick revision
- SQL for ACID + relations; NoSQL for scale + flexible/simple access patterns.
- Leader–follower scales reads; watch replication lag.
- Shard by a well-distributed key; consistent hashing minimizes data movement.
- Shard last: cache → replicas → vertical → shard.
