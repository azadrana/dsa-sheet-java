# 06 · Data Management: Saga, Outbox, CQRS, Event Sourcing

Demos:
- [`SagaDemo.java`](SagaDemo.java): orchestrated saga with compensation
- [`OutboxDemo.java`](OutboxDemo.java): the dual-write problem and the transactional outbox
- [`EventSourcingCqrsDemo.java`](EventSourcingCqrsDemo.java): event store, replay, read model

## The problem
With a **database per service**, "place order" touches Order DB, Inventory DB and Payment DB. A normal ACID transaction can't cover three databases.

### Why not 2PC (two-phase commit)?
A coordinator asks everyone to **prepare**, then tells everyone to **commit**.
- ❌ Blocking: if the coordinator dies after prepare, participants hold locks.
- ❌ Slow, and every service must be up at the same time (bad availability).
- ❌ Many modern stores and brokers don't support XA.
→ Microservices use **sagas** and **eventual consistency** instead.

## Saga
A sequence of **local transactions**. Each step publishes an event or reply that triggers the next step. If a step fails, previously completed steps are undone by **compensating transactions**.

| | Choreography | Orchestration |
|---|---|---|
| How | each service listens to events and reacts | a central orchestrator tells each service what to do |
| Coupling | services know each other's events | services know only the orchestrator |
| Visibility | flow is spread out (hard to follow) | flow in one place (easy to follow, monitor) |
| Best for | 2–4 simple steps | complex flows |
| Tools | Kafka events | Temporal, Camunda, Axon, a hand-written state machine |

```
Choreography:  OrderCreated → [Inventory] StockReserved → [Payment] PaymentFailed → [Inventory] release stock → [Order] cancel
Orchestration: Orchestrator → reserve stock ✔ → charge payment ✘ → release stock (compensate) → cancel order
```

Compensation is a **semantic undo** (refund, release stock, cancel), not a DB rollback. Some steps can't be undone (email sent), so put them **last**, or compensate with a "sorry" email.
Because intermediate states are visible (order is PENDING), sagas lack Isolation. Use status fields (PENDING/CONFIRMED) and **semantic locks**.

## Transactional Outbox
**Dual-write problem**: `save(order)` then `kafka.send(event)`. A crash in between → DB and events disagree.
**Fix**: in the **same local transaction**, insert the order **and** an `outbox` row. A relay publishes outbox rows to the broker:
- Polling publisher: `SELECT * FROM outbox WHERE published = false`.
- **CDC (Change Data Capture)**: Debezium reads the DB transaction log → Kafka. Lower latency, no polling.

The relay may publish twice → consumers must be **idempotent** (and the **Inbox** pattern stores received ids).

## CQRS (Command Query Responsibility Segregation)
Separate **write model** (commands, validation, normalized DB) from **read model(s)** (denormalized views optimized for queries, e.g. Elasticsearch, Redis), kept in sync with events.
- ✅ Scale reads and writes separately, fast queries, joins across services via a read model.
- ❌ More moving parts, read model is **eventually consistent** (stale for a moment).

## Event Sourcing
Store **events** (`Deposited 500`, `Withdrawn 200`) instead of current state. Current state = replay (with periodic **snapshots** for speed).
- ✅ Full audit trail, time travel ("balance on 1 March?"), rebuild new read models anytime, natural fit with events.
- ❌ Learning curve, event schema evolution (versioning), querying needs CQRS projections.
Often combined: **Event Sourcing (write side) + CQRS (read side)**.

## Querying across services
1. **API composition**: gateway/BFF calls Order + Customer services and merges (simple; can be slow).
2. **CQRS read model**: a "order-history-view" service subscribes to events from many services and stores a joined view.
3. Data **replication** of reference data via events (each service keeps the bits it needs).

## Consistency vocabulary
- **Strong consistency**: every read sees the latest write.
- **Eventual consistency**: replicas/read models converge after a short delay.
- **CAP**: during a network **P**artition you choose **C**onsistency or **A**vailability (see [System Design Basics](../../09-System-Design-Basics/)).

## Quick revision
- No distributed ACID → saga of local transactions + compensations.
- Choreography (events, decentralized) vs orchestration (central coordinator).
- Outbox = event row in the same transaction + relay/CDC → no lost events; consumers idempotent.
- CQRS = separate read/write models. Event sourcing = state as a log of events.
