# 10 · Microservices Interview Questions (55)

Short answers for revision. The lesson number is in brackets.

## Fundamentals
1. **What are microservices?** Small, independently deployable services, each owning one business capability and its data, communicating over the network. [01]
2. **Advantages?** Independent deploy and scaling, fault isolation, team autonomy, technology freedom. [01]
3. **Disadvantages?** Distributed complexity, network latency/failures, eventual consistency, harder testing and debugging, DevOps cost. [01]
4. **When not to use them?** Small team, new/unclear domain, no CI/CD or monitoring maturity. Start with a modular monolith. [01]
5. **What is a distributed monolith?** Services that must deploy together or share a DB: the costs of both, the benefits of neither. [01]
6. **Strangler Fig pattern?** Gradually route features from a monolith to new services behind a proxy until the monolith can be removed. [01]
7. **12-factor app?** Cloud-native principles: config in env, stateless processes, logs as streams, dev/prod parity, etc. [01]
8. **How do you decide service boundaries?** Business capabilities / DDD bounded contexts; high cohesion, loose coupling. [02]
9. **Bounded context?** A boundary where a domain model has one consistent meaning; often one service. [02]
10. **Aggregate?** A cluster of objects modified together through a root; the consistency/transaction boundary. [02]
11. **Why database per service?** Loose coupling and independent schema changes/scaling. Downside: no joins or ACID across services. [02]

## Communication
12. **Sync vs async communication?** Sync (REST/gRPC) waits for a reply and couples availability. Async (messaging) decouples via a broker, eventually consistent. [03]
13. **REST vs gRPC?** JSON/HTTP1.1, human friendly, public APIs vs Protobuf/HTTP2, fast, streaming, internal APIs. [03]
14. **Kafka vs RabbitMQ?** Distributed log with retention, replay, partitions, huge throughput vs queue broker with rich routing and per-message acks. [03]
15. **How does Kafka keep order?** Only within a partition; use the entity id as the key so its events go to one partition. [03]
16. **Consumer group?** Consumers sharing a topic's partitions; each partition goes to one consumer in the group; each group gets all messages. [03]
17. **Delivery guarantees?** At-most-once, at-least-once (common), exactly-once (costly). [03]
18. **Idempotent consumer?** Processing a duplicate message has no extra effect (store processed ids / natural idempotency). [03]
19. **Dead letter queue?** Where messages go after repeated processing failures, so the main flow continues. [03]
20. **Feign client?** Declarative HTTP client interface from Spring Cloud OpenFeign. [03]

## Gateway, discovery, config
21. **What does an API gateway do?** Single entry: routing, auth, rate limiting, SSL, aggregation, logging. [04]
22. **BFF pattern?** A separate backend/gateway per client type (mobile, web). [04]
23. **Service discovery?** Finding live instance addresses dynamically: registry (Eureka) or platform DNS (K8s Service). [04]
24. **Client-side vs server-side discovery?** Client queries the registry and load balances itself vs the platform/LB routes for it. [04]
25. **Config server?** Centralized external configuration per environment (Spring Cloud Config, ConfigMaps). [04]
26. **Where do secrets go?** Vault / cloud secrets manager / K8s Secrets. Never Git. [04]

## Resilience
27. **Cascading failure?** A slow/failed service exhausts callers' resources, which then fail their callers. [05]
28. **Circuit breaker?** Stops calling a failing service (OPEN), periodically tests it (HALF_OPEN), resumes on success (CLOSED). [05]
29. **Retry best practices?** Only transient errors and idempotent operations, exponential backoff + jitter, limited attempts. [05]
30. **Bulkhead?** Isolate resources (thread pools/concurrency limits) per dependency so one can't sink everything. [05]
31. **Rate limiting algorithms?** Token bucket, leaky bucket, fixed window, sliding window log/counter. [05]
32. **Timeouts: why?** Without them threads wait forever; always set connect and read timeouts. [05]
33. **Idempotency key?** Client-generated unique key so retried POSTs (payments) are processed once. [05]
34. **Resilience4j vs Hystrix?** Hystrix is in maintenance mode; Resilience4j is lightweight, modular, and the Spring Cloud default. [05]

## Data
35. **Why not distributed transactions (2PC)?** Blocking, slow, poor availability, limited support. [06]
36. **What is a saga?** A sequence of local transactions with compensating actions on failure. [06]
37. **Choreography vs orchestration?** Services react to each other's events vs a central coordinator directs the steps. [06]
38. **Compensating transaction?** A business-level undo (refund, release stock). [06]
39. **Dual-write problem?** Writing to a DB and a broker separately can leave them inconsistent on a crash. [06]
40. **Transactional outbox?** Store the event in an outbox table in the same DB transaction; a relay/CDC publishes it. [06]
41. **CQRS?** Separate models for writes and reads; read models updated from events. [06]
42. **Event sourcing?** Persist state changes as an append-only event log; rebuild state by replay. [06]
43. **How to query data across services?** API composition or a CQRS read model built from events. [06]
44. **Eventual consistency?** Data across services becomes consistent after a short delay rather than instantly. [06]

## Security, observability, deployment
45. **How do you secure microservices?** OAuth2/OIDC with JWT at the gateway and services, mTLS between services, least privilege, secrets management. [07]
46. **JWT vs opaque token?** JWT is self-contained and validated locally (hard to revoke early); opaque needs an introspection call. [07]
47. **Service-to-service auth?** OAuth2 client credentials or mTLS (service mesh). [07]
48. **Distributed tracing?** A trace id propagated across services, with spans timing each hop (OpenTelemetry, Zipkin). [08]
49. **Three pillars of observability?** Logs, metrics, traces. [08]
50. **Liveness vs readiness probe?** Restart a stuck container vs remove it from traffic until ready. [08]
51. **What is an SLO?** A reliability target (e.g. 99.9% success); the error budget is what's left. [08]
52. **Deployment strategies?** Rolling, blue-green, canary, feature flags. [09]
53. **Contract testing?** Verify consumer–provider API compatibility without deploying both (Pact, Spring Cloud Contract). [09]
54. **Service mesh?** Sidecar proxies providing mTLS, retries, traffic control, telemetry (Istio, Linkerd). [09]
55. **How to version APIs?** URI (`/v1`), header, or media type; prefer additive backward-compatible changes. [09]
