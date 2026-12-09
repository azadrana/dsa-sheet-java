# 03 · Communication: Sync and Async

Demo: [`MessagingDemo.java`](MessagingDemo.java) (partitions, ordering by key, consumer groups, idempotent consumer, DLQ)

## Synchronous vs asynchronous
| | Synchronous (request/response) | Asynchronous (messaging/events) |
|---|---|---|
| How | REST, gRPC, GraphQL | Kafka, RabbitMQ, SQS, Pub/Sub |
| Caller waits? | yes | no (fire and forget, or reply later) |
| Coupling | temporal: both must be up | decoupled: the broker stores messages |
| Good for | queries, need an answer now (get price) | workflows, notifications, fan-out, spikes |
| Risk | cascading failures, latency adds up | eventual consistency, duplicates, ordering, harder debugging |

> Real-life example: a phone call is synchronous (both must be free at the same time). WhatsApp is asynchronous (send now, the other person reads later).

## REST vs gRPC vs GraphQL
| | REST | gRPC | GraphQL |
|---|---|---|---|
| Format | JSON over HTTP/1.1 | Protobuf (binary) over HTTP/2 | JSON, single endpoint |
| Contract | OpenAPI (optional) | `.proto` (required, code generated) | schema |
| Speed | good | fastest, streaming | depends |
| Best for | public APIs, browsers | internal service-to-service | flexible client-driven queries (mobile/BFF) |

### Calling another service in Spring
```java
// Declarative HTTP client (OpenFeign, from Spring Cloud)
@FeignClient(name = "inventory-service")          // name resolved via service discovery
public interface InventoryClient {
    @GetMapping("/api/v1/stock/{sku}")
    StockResponse getStock(@PathVariable String sku);
}

// Or Spring 6 built in: RestClient / @HttpExchange interfaces
RestClient client = RestClient.create("http://inventory-service");
StockResponse stock = client.get().uri("/api/v1/stock/{sku}", sku).retrieve().body(StockResponse.class);
```
Always set **timeouts** and wrap calls with **circuit breaker + retry** (lesson 05).

## Messaging concepts
| Concept | Meaning |
|---|---|
| **Queue (point-to-point)** | each message processed by **one** consumer (work distribution) |
| **Topic (pub/sub)** | each **subscriber group** gets a copy (fan-out) |
| **Partition** (Kafka) | a topic is split into ordered logs; the **key** decides the partition → order per key |
| **Consumer group** | consumers sharing work; each partition is read by one consumer of the group |
| **Offset** | position of a consumer in a partition; committed after processing |
| **DLQ** | dead letter queue for messages that keep failing |

### Delivery guarantees
| Guarantee | Meaning | How |
|---|---|---|
| At-most-once | may lose, never duplicates | commit offset before processing |
| **At-least-once** (common) | never lose, may duplicate | commit after processing → **idempotent consumers** |
| Exactly-once | effectively once | Kafka transactions / idempotent producer + dedupe; costly |

**Idempotent consumer**: store processed event ids (unique key) and skip repeats, or make the operation naturally idempotent (`SET status = 'PAID'` instead of `balance = balance - 100`).

## Kafka vs RabbitMQ
| | Kafka | RabbitMQ |
|---|---|---|
| Model | distributed **log**, messages kept for days (replay!) | **broker with queues**, messages deleted when acked |
| Throughput | very high (millions/s) | high |
| Ordering | per partition | per queue |
| Routing | simple (topic + key) | rich (exchanges: direct, topic, fanout, headers) |
| Use | event streaming, event sourcing, analytics, logs | task queues, RPC, complex routing |

### Spring Kafka in 10 lines
```java
@Service
class OrderEvents {
    private final KafkaTemplate<String, OrderPlaced> kafka;
    OrderEvents(KafkaTemplate<String, OrderPlaced> kafka) { this.kafka = kafka; }
    void publish(OrderPlaced event) { kafka.send("orders", event.orderId(), event); }  // key = orderId → ordered per order
}

@Component
class EmailListener {
    @KafkaListener(topics = "orders", groupId = "email-service")
    void on(OrderPlaced event) { /* idempotent: check event id first */ }
}
```

## Event types
- **Event notification**: "OrderPlaced{id}", and consumers call back for details.
- **Event-carried state transfer**: the event carries the data consumers need (fewer calls, bigger events).
- **Domain event** vs **integration event**: internal to a service vs published contract for others (version it!).

## Quick revision
- Sync = simple but couples availability; async = decoupled but eventually consistent.
- REST public, gRPC internal and fast, GraphQL flexible clients.
- Kafka: partitions + key ordering + consumer groups + replay. RabbitMQ: queues + routing.
- At-least-once + idempotent consumer is the standard. DLQ for poison messages.
