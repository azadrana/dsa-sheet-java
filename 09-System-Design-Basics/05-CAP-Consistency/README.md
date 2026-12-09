# 05 · CAP Theorem and Consistency Models

## CAP theorem
In a distributed system, when a **network Partition** happens, you must choose between:
- **C**onsistency: every read gets the latest write (or an error).
- **A**vailability: every request gets a (non-error) response, possibly stale.

Partitions **will** happen, so the real choice is **CP or AP during a partition**.

> Real-life example: two bank branches lose their phone line. Either they stop serving withdrawals until the line is back (CP: correct but unavailable), or they keep serving and reconcile later, maybe allowing an overdraft (AP: available but temporarily inconsistent).

| Choice | Behavior during a partition | Examples | Use for |
|---|---|---|---|
| **CP** | refuse/timeout some requests to stay correct | ZooKeeper, etcd, HBase, MongoDB (default majority writes), Spanner | payments, inventory counts, leader election, config |
| **AP** | answer with possibly stale data, reconcile later | Cassandra, DynamoDB (default), Couchbase, DNS | social feeds, likes, shopping carts, product views |

## PACELC (more complete)
**If P**artition → choose **A** or **C**; **E**lse (normal operation) → choose **L**atency or **C**onsistency.
Example: Cassandra/DynamoDB = PA/EL (fast, eventually consistent); Spanner = PC/EC.

## Consistency models (strong → weak)
| Model | Guarantee | Example |
|---|---|---|
| **Linearizable (strong)** | behaves like a single copy; reads see the latest write | bank balance, locks |
| **Sequential** | all nodes see operations in the same order | |
| **Causal** | cause before effect (a reply is never seen before its comment) | comments, chat |
| **Read-your-writes** | you always see your own updates | profile edit |
| **Monotonic reads** | you never see older data after newer | refreshing a feed |
| **Eventual** | if writes stop, all replicas converge eventually | like counts, DNS |

## ACID vs BASE
| ACID (SQL) | BASE (many NoSQL) |
|---|---|
| Atomic, Consistent, Isolated, Durable | **B**asically **A**vailable, **S**oft state, **E**ventually consistent |
| correctness first | availability and scale first |

## Tunable consistency (quorums)
N replicas, write to W, read from R. If **R + W > N**, read and write sets overlap, so reads see the latest write (demo in [08](../08-Distributed-Building-Blocks/BuildingBlocksDemo.java)).
- N=3, W=2, R=2 → consistent reads.
- N=3, W=1, R=1 → fastest, eventual.
Cassandra: `CONSISTENCY QUORUM / ONE / ALL`.

## Conflict resolution (AP systems)
- **Last write wins (LWW)** by timestamp: simple, can lose updates (clock skew).
- **Vector clocks**: detect concurrent updates, let the app merge (Dynamo).
- **CRDTs**: data types that merge automatically (counters, sets), e.g. collaborative editing.

## Quick revision
- CAP: during a partition choose C or A. CP for money, AP for feeds.
- PACELC adds the latency vs consistency trade-off in normal times.
- Strong → causal → read-your-writes → eventual.
- R + W > N gives consistent quorum reads.
