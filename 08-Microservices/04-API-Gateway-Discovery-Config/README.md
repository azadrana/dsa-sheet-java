# 04 · API Gateway, Service Discovery and Configuration

Demo: [`ServiceDiscoveryDemo.java`](ServiceDiscoveryDemo.java) (registration, heartbeats, eviction, round-robin load balancing)

## API Gateway
A single entry point between clients and services.

```
Mobile / Web ──► API Gateway ──► /users/**    → user-service
                    │        ──► /orders/**   → order-service
   auth, rate limit,│        ──► /payments/** → payment-service
   routing, logging ┘
```
Responsibilities: **routing**, **authentication** (validate JWT once), **rate limiting**, SSL termination, CORS, request/response transformation, **aggregation** (one call → many services), caching, metrics.
Tools: **Spring Cloud Gateway**, Kong, NGINX, AWS API Gateway, Envoy.

```yaml
# Spring Cloud Gateway (application.yml)
spring:
  cloud:
    gateway:
      routes:
        - id: orders
          uri: lb://order-service          # lb:// = resolve through service discovery + load balance
          predicates:
            - Path=/api/orders/**
          filters:
            - StripPrefix=1
            - name: CircuitBreaker
              args: { name: ordersCB, fallbackUri: forward:/fallback/orders }
```

**BFF (Backend for Frontend)**: a separate gateway per client type (mobile BFF, web BFF), each shaped for its UI.
Keep gateways thin: no business logic.

## Service discovery
Instances start and die all the time (autoscaling, deploys), so IP addresses can't be hard-coded.

| Type | How | Example |
|---|---|---|
| **Client-side** | client asks the registry, then picks an instance itself | Eureka + Spring Cloud LoadBalancer |
| **Server-side** | client calls a fixed name/LB; the platform routes | **Kubernetes Service** (DNS `order-service.default.svc`), AWS ALB |

Registry flow: **register** on startup → **heartbeat** every N seconds → registry **evicts** instances that stop sending heartbeats → **deregister** on graceful shutdown.
On Kubernetes you usually don't need Eureka: Services + DNS do discovery, and readiness probes decide who gets traffic.

## Load balancing algorithms
Round robin, weighted round robin, least connections, random, consistent hashing (sticky by key), latency-aware.

## Centralized configuration
Config must live **outside** the code (12-factor), per environment (dev/test/prod).
- **Spring Cloud Config Server** (backed by Git), **Kubernetes ConfigMaps/Secrets**, Consul, AWS Parameter Store.
- **Secrets** (DB passwords, API keys) go to a vault: HashiCorp Vault, AWS Secrets Manager, K8s Secrets (encrypted at rest). Never in Git.
- Refresh without restart: `@RefreshScope` + Spring Cloud Bus, or a rolling restart on K8s.

## Spring Cloud cheat sheet
| Need | Spring Cloud project | Kubernetes alternative |
|---|---|---|
| Gateway | Spring Cloud Gateway | Ingress / Gateway API |
| Discovery | Netflix Eureka | Service + DNS |
| Client LB | Spring Cloud LoadBalancer | kube-proxy / service mesh |
| Config | Spring Cloud Config | ConfigMap, Secret |
| HTTP client | OpenFeign | – |
| Resilience | Spring Cloud Circuit Breaker (Resilience4j) | service mesh (Istio) policies |
| Messaging abstraction | Spring Cloud Stream | – |

Version pairing: Spring Boot **3.5.x** ↔ Spring Cloud **2025.0.x**.

## Quick revision
- Gateway = single entry: routing, auth, rate limit, aggregation. Keep it thin. BFF per client.
- Discovery: register + heartbeat + evict. Client-side (Eureka) vs server-side (K8s Service).
- Config outside code; secrets in a vault.
