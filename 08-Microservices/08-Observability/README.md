# 08 · Observability: Logs, Metrics, Traces

One user request may cross 10 services. When it's slow or fails, you need to find **where** and **why**.

## The three pillars
| Pillar | Answers | Tools |
|---|---|---|
| **Logs** | what happened, in detail | Logback/SLF4J → ELK (Elasticsearch, Logstash, Kibana), Loki, Splunk |
| **Metrics** | how much / how fast, over time (numbers) | Micrometer → **Prometheus** → **Grafana** |
| **Traces** | the path and timing of one request across services | Micrometer Tracing / **OpenTelemetry** → Zipkin, Jaeger, Tempo |

## Distributed tracing
```
traceId=abc123
├─ gateway        span 1   120 ms
│  ├─ order-svc   span 2    95 ms
│  │  ├─ DB query span 3    10 ms
│  │  └─ payment  span 4    80 ms   ← the slow one
```
- **Trace** = the whole request. **Span** = one operation (has start, duration, parent).
- The trace id is propagated in headers (`traceparent`, W3C Trace Context) automatically by Micrometer Tracing / OpenTelemetry for RestClient, Feign, Kafka.
- Put the `traceId` in every log line, so you can search all logs for one request.

```properties
# Spring Boot 3
management.tracing.sampling.probability=0.1        # trace 10% of requests in prod
logging.pattern.level=%5p [${spring.application.name:},%X{traceId:-},%X{spanId:-}]
```

## Logging best practices
- **Structured logs** (JSON) so the log system can filter by fields.
- **Correlation/trace id** in every line (MDC).
- Correct levels: ERROR (needs action), WARN, INFO (business events), DEBUG (dev).
- Never log secrets or personal data.
- Log to stdout; the platform ships the logs (12-factor).

## Metrics that matter
- **RED** for services: **R**ate (req/s), **E**rrors (%), **D**uration (latency p50/p95/p99).
- **USE** for resources: **U**tilization, **S**aturation, **E**rrors (CPU, memory, connection pool).
- **Four golden signals** (Google SRE): latency, traffic, errors, saturation.
- Business metrics: orders/minute, payment failures.
- Use **percentiles**, not averages (p99 shows the slow users).

Spring Boot Actuator exposes `/actuator/health`, `/actuator/prometheus`, `/actuator/metrics`.
```java
Counter.builder("orders.placed").tag("channel", "web").register(registry).increment();
```

## Alerting and SLOs
- **SLI**: a measured indicator (99.2% of requests < 300 ms).
- **SLO**: the target (99.9% success over 30 days).
- **SLA**: the contract with customers (with penalties).
- **Error budget** = 100% − SLO; when it's spent, focus on reliability over features.
- Alert on symptoms users feel (error rate, latency), not on every CPU spike.

## Health checks
- **Liveness**: is the process stuck? → restart. (`/actuator/health/liveness`)
- **Readiness**: can it serve traffic now (DB connected, warmed up)? → add or remove from the load balancer. (`/actuator/health/readiness`)

## Quick revision
- Logs (details), metrics (numbers over time), traces (request path).
- Trace id propagated in headers and printed in logs.
- RED / golden signals; percentiles; alert on SLO symptoms.
- Liveness = restart, readiness = traffic.
