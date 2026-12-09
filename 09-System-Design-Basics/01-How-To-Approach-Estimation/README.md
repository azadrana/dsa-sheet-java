# 01 · How to Approach a System Design Interview + Estimation

## HLD vs LLD
| HLD (High-Level Design) | LLD (Low-Level Design) |
|---|---|
| Boxes and arrows: services, databases, caches, queues | Classes, interfaces, methods, design patterns |
| "Design YouTube" | "Design a parking lot" |
| Scalability, availability, trade-offs | OOP, SOLID, clean code |
| Lessons 01–08 here | Lessons 09–10 here |

## A 45-minute framework (use it every time)
| Step | Time | What to do |
|---|---|---|
| 1. **Requirements** | 5 min | Functional (what it does) + non-functional (scale, latency, availability, consistency). Ask questions! Agree on scope |
| 2. **Estimation** | 5 min | Users, QPS, storage, bandwidth (back-of-the-envelope) |
| 3. **API design** | 5 min | Main endpoints / events |
| 4. **Data model** | 5 min | Entities, SQL vs NoSQL, keys |
| 5. **High-level design** | 10 min | Draw: client → LB → services → cache → DB → queue... |
| 6. **Deep dive** | 10 min | Bottlenecks: sharding, caching, hot keys, consistency, failure handling |
| 7. **Wrap up** | 5 min | Trade-offs, monitoring, future improvements |

> Real-life example: like an architect building a house. First ask how many people will live there and the budget (requirements), estimate the rooms needed (estimation), draw the floor plan (HLD), then design the wiring of one room (deep dive).

## Non-functional requirements checklist
Scalability · Availability (99.9%?) · Latency (p99 < 200 ms?) · Consistency (strong or eventual?) · Durability · Security · Cost.

## Numbers every engineer should know (approximate)
| Operation | Time |
|---|---|
| L1 cache reference | 1 ns |
| Main memory reference | 100 ns |
| Read 1 MB sequentially from memory | 0.01 ms (10 µs) |
| SSD random read | 0.1 ms (100 µs) |
| Read 1 MB sequentially from SSD | 0.25–1 ms |
| Round trip within a data center | 0.5 ms |
| HDD seek | 10 ms |
| Round trip India ↔ US | 150–250 ms |
Lesson: memory ≫ SSD ≫ network ≫ disk seek. Cache hot data in memory; avoid cross-region round trips.

### Availability ("nines")
| Availability | Downtime per year | per month |
|---|---|---|
| 99% | 3.65 days | 7.3 hours |
| 99.9% | 8.76 hours | 43.8 min |
| 99.99% | 52.6 min | 4.4 min |
| 99.999% | 5.26 min | 26 s |
Two components in **series** each 99.9% → 99.8% total. In **parallel** (redundant) → 99.9999%.

## Back-of-the-envelope estimation
Useful shortcuts: **1 day ≈ 86,400 s ≈ 10^5 s**. 1 million requests/day ≈ **12 QPS**. Peak ≈ 2–3× average.
Powers of 2: 2^10 ≈ 1 thousand (KB), 2^20 ≈ 1 million (MB), 2^30 ≈ 1 billion (GB), 2^40 ≈ 1 trillion (TB).

### Worked example: a Twitter-like service
- 300 M monthly users, 50% daily → **150 M DAU**.
- Each posts 2 tweets/day → 300 M tweets/day → 300 M / 10^5 ≈ **3,500 writes/s** (peak ~7,000).
- Each reads the timeline 20 times/day → 3 B reads/day → **~35,000 reads/s**. **Read heavy (10:1)** → caching matters.
- Tweet size ~300 bytes text + metadata ≈ 1 KB → 300 GB/day → **~110 TB/year** (before media and replication ×3).
- 10% tweets have an image of 500 KB → 30 M × 500 KB = 15 TB/day of media → object storage + CDN.

State assumptions out loud, round aggressively, and focus on the **order of magnitude**.

## Quick revision
- Requirements → estimation → API → data → HLD → deep dive → trade-offs.
- 1 day ≈ 10^5 s; 1 M/day ≈ 12 QPS; peak 2–3×.
- Memory ns, SSD 100 µs, data center RTT 0.5 ms, cross-continent 150 ms.
- 99.9% ≈ 8.8 h/year down; 99.99% ≈ 53 min.
