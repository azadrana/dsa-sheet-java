# 08 · Microservices

How to design, connect, protect and run a system made of many small services.
Concepts are explained in each `README.md`; core patterns are implemented as **runnable Java demos** (no infrastructure needed).

## Study order
| # | Lesson | Topics | Demo |
|---|---|---|---|
| 01 | [Monolith vs microservices](01-Monolith-vs-Microservices/) | trade-offs, modular monolith, strangler fig, 12-factor | – |
| 02 | [Decomposition & DDD](02-Decomposition-DDD/) | bounded context, aggregate, database per service | – |
| 03 | [Communication & messaging](03-Communication-Messaging/) | REST/gRPC, Kafka vs RabbitMQ, delivery guarantees | [MessagingDemo](03-Communication-Messaging/MessagingDemo.java) |
| 04 | [Gateway, discovery, config](04-API-Gateway-Discovery-Config/) | Spring Cloud Gateway, Eureka vs K8s, config & secrets | [ServiceDiscoveryDemo](04-API-Gateway-Discovery-Config/ServiceDiscoveryDemo.java) |
| 05 | [Resilience patterns](05-Resilience-Patterns/) | timeout, retry, circuit breaker, bulkhead, rate limiter | [ResiliencePatterns](05-Resilience-Patterns/ResiliencePatterns.java) |
| 06 | [Data: saga, outbox, CQRS](06-Data-Management-Saga-Outbox/) | 2PC vs saga, outbox/CDC, CQRS, event sourcing | [Saga](06-Data-Management-Saga-Outbox/SagaDemo.java), [Outbox](06-Data-Management-Saga-Outbox/OutboxDemo.java), [EventSourcing](06-Data-Management-Saga-Outbox/EventSourcingCqrsDemo.java) |
| 07 | [Security](07-Security/) | OAuth2/OIDC, JWT, mTLS, zero trust | – |
| 08 | [Observability](08-Observability/) | logs, metrics, tracing, SLOs, probes | – |
| 09 | [Deployment](09-Deployment-Docker-Kubernetes/) | Docker, Kubernetes, rolling/blue-green/canary, CI/CD, testing | – |
| 10 | [Interview questions](10-Interview-Questions/) | 55 short Q&A | – |

## Run the demos
```bash
bash run-all.sh 08-Microservices                          # from the repo root
# or one demo
cd 08-Microservices/05-Resilience-Patterns && java ResiliencePatterns.java
```

## Reference architecture (e-commerce)
```mermaid
flowchart LR
    C[Web / Mobile] --> G[API Gateway<br/>auth, rate limit]
    G --> U[User Service]
    G --> O[Order Service]
    G --> P[Product Service]
    O -- REST + circuit breaker --> I[Inventory Service]
    O -- OrderPlaced --> K[(Kafka)]
    K --> PAY[Payment Service]
    K --> N[Notification Service]
    U --- UDB[(Users DB)]
    O --- ODB[(Orders DB + outbox)]
    P --- PDB[(Products DB)]
    I --- IDB[(Inventory DB)]
    PAY --- PAYDB[(Payments DB)]
```

## 1-minute revision
- Own your data, deploy independently, split by business capability.
- Sync for queries, async events for workflows; consumers idempotent.
- Timeouts + retry (backoff) + circuit breaker + bulkhead + fallback.
- Saga + outbox instead of distributed transactions; CQRS for cross-service reads.
- Gateway authenticates (JWT), services authorize; mTLS inside.
- Logs + metrics + traces with a trace id everywhere; liveness vs readiness.
- Docker + Kubernetes + canary deployments + contract tests.
