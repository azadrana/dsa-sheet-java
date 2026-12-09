# 02 · Scalability and Load Balancing

Demo: [`LoadBalancerAlgorithms.java`](LoadBalancerAlgorithms.java)

## Vertical vs horizontal scaling
| Vertical (scale up) | Horizontal (scale out) |
|---|---|
| Bigger machine (more CPU/RAM) | More machines |
| Simple, no code change | Needs a load balancer + stateless app |
| Hard limit, single point of failure | Practically unlimited, fault tolerant |
| Good first step, databases | Web/app servers, caches, NoSQL |

> Real-life example: vertical = hiring one super-fast cashier. Horizontal = opening more cash counters.

## Stateless services
Horizontal scaling needs servers that **don't keep user state in memory**. Move state out:
sessions → Redis / JWT; files → object storage (S3); data → database.
Then any server can handle any request, and servers can be added or removed freely.

## Load balancer (LB)
Distributes traffic across servers, does **health checks** (removes dead servers), and gives one public endpoint.

| Layer | Works on | Can do | Examples |
|---|---|---|---|
| **L4** (transport) | IP + port (TCP/UDP) | very fast, no content inspection | AWS NLB, HAProxy (TCP mode) |
| **L7** (application) | HTTP: URL, headers, cookies | path routing, SSL termination, sticky sessions, compression | NGINX, AWS ALB, Envoy |

### Algorithms (see demo)
| Algorithm | When |
|---|---|
| Round robin | equal servers, similar requests |
| Weighted round robin | servers of different sizes |
| Least connections | long or uneven requests (websockets, uploads) |
| Least response time | latency-sensitive |
| IP hash / consistent hash | sticky sessions, cache affinity |
| Random (power of two choices) | pick 2 random, use the less loaded; simple and great at scale |

### Avoid the LB as a single point of failure
Run LBs in an **active-passive** pair (floating IP / keepalived) or use a managed, multi-AZ cloud LB. **DNS** (GeoDNS, latency routing) balances across regions.

## Scaling the whole stack (typical journey)
1. Single server (app + DB).
2. Separate DB server.
3. Load balancer + multiple **stateless** app servers.
4. **Cache** (Redis) in front of the DB; **CDN** for static files.
5. DB **read replicas**; then **sharding** for writes.
6. **Message queues** for async work (emails, video processing).
7. Split into services; multiple **data centers/regions**.

## Autoscaling
Add/remove instances by CPU, request rate or queue length (K8s HPA, AWS ASG). Needs fast startup and stateless apps.

## Quick revision
- Scale up = bigger box; scale out = more boxes (needs statelessness).
- L4 = fast TCP routing; L7 = HTTP-aware routing.
- Algorithms: RR, weighted, least connections, IP/consistent hash.
- Remove single points of failure: redundant LBs, multi-AZ.
