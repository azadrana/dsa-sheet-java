# 02 · Decomposition and Domain-Driven Design (DDD)

The hardest part of microservices is **where to draw the boundaries**.

## Ways to split
| Strategy | Idea | Example (e-commerce) |
|---|---|---|
| By **business capability** | what the business does | Catalog, Ordering, Payment, Shipping, Notification |
| By **subdomain (DDD)** | core / supporting / generic parts of the domain | Core: pricing & recommendations; Generic: auth, email |
| By **volatility / scaling** | split what changes or scales differently | Search (read heavy) apart from Checkout |

Never split by technical layer (a "DB service", a "UI service"): every feature would touch all of them.

## DDD vocabulary
| Term | Meaning | Example |
|---|---|---|
| **Domain** | the business problem area | online shopping |
| **Ubiquitous language** | the same words in code and in business talk | "Order", "Shipment", not "Data1" |
| **Bounded context** | a boundary inside which a model and its words have one meaning. A **good candidate for one microservice** | "Product" in Catalog (description, images) vs in Inventory (SKU, quantity) |
| **Entity** | object with identity that changes over time | Order #42 |
| **Value object** | defined only by its values, immutable | Money(500, INR), Address |
| **Aggregate** | cluster of objects changed together with one root; the **transaction boundary** | Order (root) + OrderLines |
| **Aggregate root** | the only entry point to modify the aggregate | `order.addLine(...)`, never `orderLine.setQty()` directly |
| **Domain event** | something that happened, in past tense | `OrderPlaced`, `PaymentFailed` |
| **Repository** | load/save aggregates | `OrderRepository` |
| **Context map** | how bounded contexts relate | Ordering → Payment (customer/supplier) |
| **Anti-corruption layer** | a translator that protects your model from another system's model | adapter around a legacy ERP |

## Rules of thumb for good services
1. **High cohesion**: things that change together stay together.
2. **Loose coupling**: a change in one service rarely forces a change in another.
3. **Own your data**: no other service reads your tables. Share through APIs/events.
4. One aggregate per transaction; reference other aggregates **by id**.
5. Teams of 5–9 people can own a service end to end (the "two-pizza team").

## Database per service
Each service has a private schema/database (it could even be a different type: Postgres for orders, Elasticsearch for search, Redis for carts).
Consequences:
- No cross-service joins → use **API composition** (gateway/BFF calls several services) or **CQRS read models** built from events.
- No cross-service ACID transactions → **Saga** + **eventual consistency** (lesson 06).

## Quick revision
- Split by business capability / bounded context, not by technical layer.
- Aggregate = transaction boundary; reference other aggregates by id.
- Database per service → API composition, CQRS, sagas.
