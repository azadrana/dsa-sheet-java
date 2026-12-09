# 01 · Monolith vs Microservices

## Definitions
- **Monolith**: one deployable application containing all features (users, orders, payments) and usually one database.
- **Microservices**: the application is split into small, **independently deployable** services. Each one owns **one business capability** and **its own data**, and they talk over the network (HTTP/gRPC/messaging).

> Real-life example: a monolith is one big restaurant kitchen where one team cooks everything. Microservices are a food court: separate counters (pizza, chinese, juice), each with its own staff, stock and opening hours. If the juice counter closes, you can still buy pizza.

```
Monolith                               Microservices
┌──────────────────────────┐           ┌────────┐  ┌────────┐  ┌─────────┐
│ Users | Orders | Payment │           │ User   │  │ Order  │  │ Payment │
│      one codebase        │    →      │ svc    │  │ svc    │  │ svc     │
└────────────┬─────────────┘           └───┬────┘  └───┬────┘  └────┬────┘
        ┌────┴────┐                      ┌─┴──┐     ┌──┴─┐       ┌──┴─┐
        │ one DB  │                      │ DB │     │ DB │       │ DB │
        └─────────┘                      └────┘     └────┘       └────┘
```

## Comparison
| | Monolith | Microservices |
|---|---|---|
| Deployment | whole app every time | each service separately |
| Scaling | scale everything together | scale only the hot service |
| Tech stack | one | can differ per service (polyglot) |
| Failure | one bug can crash everything | failure isolated (if designed well) |
| Team | everyone in one codebase | small teams own services (Conway's law) |
| Data | one DB, easy joins and ACID transactions | DB per service; no cross-service joins, eventual consistency |
| Complexity | simple to build, test, debug | distributed system: network failures, tracing, versioning, DevOps |
| Latency | in-process calls (ns) | network calls (ms) |

## When to choose what
- **Start with a (modular) monolith** for new products and small teams. It's faster to build and easier to change while the domain is unclear.
- Move to microservices when you have: **many teams** blocking each other, parts with **very different scaling** needs, a need for **independent releases**, and the DevOps maturity (CI/CD, containers, monitoring).
- **Modular monolith**: one deployable, but strict internal modules with clear boundaries. A great middle step.

## Migration: Strangler Fig pattern
Put a gateway/proxy in front of the monolith. Build new features as services and gradually route traffic for one capability at a time to the new service, until the old code can be removed.

## Anti-patterns
- **Distributed monolith**: services that must be deployed together or share one database. You get all the costs and none of the benefits.
- **Nano-services**: too small, so chatty calls everywhere.
- **Shared database** between services: tight coupling through tables.

## 12-Factor app (cloud-native basics)
Codebase in version control, explicit dependencies, **config in environment**, backing services as attached resources, build/release/run separated, **stateless processes**, port binding, scale out by processes, fast startup and graceful shutdown, dev/prod parity, **logs as event streams**, admin tasks as one-off processes.

## Quick revision
- Microservice = independently deployable, owns one capability and its data.
- Pros: independent deploy/scale, fault isolation, team autonomy. Cons: distributed complexity, eventual consistency.
- Start with a modular monolith; migrate with the Strangler Fig.
- Avoid the distributed monolith and the shared DB.
