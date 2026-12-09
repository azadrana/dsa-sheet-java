# 06 · Networking, Protocols and API Design

## What happens when you type a URL? (classic question)
1. **DNS** resolves `shop.com` → IP (browser cache → OS → resolver → root → TLD → authoritative server).
2. **TCP** handshake (SYN, SYN-ACK, ACK) with the server/LB.
3. **TLS** handshake: certificate check, keys agreed → encrypted channel (HTTPS).
4. **HTTP request** `GET /` → CDN/LB → web server → app → DB/cache.
5. **Response** (HTML) → the browser parses it, fetches CSS/JS/images (often from a CDN), renders the page.

## OSI layers you actually need
| Layer | Protocols | System design relevance |
|---|---|---|
| 7 Application | HTTP, gRPC, WebSocket, DNS, SMTP | API design, L7 load balancing |
| 4 Transport | **TCP** (reliable, ordered), **UDP** (fast, no guarantees) | L4 load balancing |
| 3 Network | IP | routing, subnets |

**TCP vs UDP**: TCP for web, APIs, files, DB connections. UDP for video calls, gaming, live streaming, DNS (speed > perfection). **QUIC/HTTP3** = reliable streams over UDP, faster connection setup.

## HTTP essentials
- Methods: `GET` (read, safe, idempotent), `POST` (create, not idempotent), `PUT` (replace, idempotent), `PATCH` (partial update), `DELETE` (idempotent).
- Status codes: **2xx** success (200, 201 Created, 204), **3xx** redirect (301 permanent, 302 temporary, 304 not modified), **4xx** client error (400, 401 unauthenticated, 403 forbidden, 404, 409 conflict, 429 too many requests), **5xx** server error (500, 502 bad gateway, 503 unavailable, 504 timeout).
- HTTP/1.1 keep-alive; **HTTP/2** multiplexing over one connection + header compression; **HTTP/3** over QUIC.

## Real-time communication
| Technique | How | Use |
|---|---|---|
| Short polling | client asks every N seconds | simple, wasteful |
| **Long polling** | server holds the request until data arrives or a timeout | notifications (fallback) |
| **Server-Sent Events (SSE)** | one-way server → client stream over HTTP | live scores, feeds, AI token streaming |
| **WebSocket** | full-duplex persistent connection | chat, multiplayer games, collaborative editing, trading |
| Webhooks | server calls *your* URL when an event happens | payment gateway callbacks, GitHub events |

## API styles
| | REST | GraphQL | gRPC |
|---|---|---|---|
| Shape | resources + HTTP verbs | one endpoint, client picks fields | RPC methods from `.proto` |
| Best for | public APIs | mobile/BFF, many entity types | internal service calls, streaming |
| Problems | over/under-fetching | caching, complex queries (limit depth) | browser support needs a proxy |

## REST API design rules
```
GET    /api/v1/users/42/orders?status=PAID&page=2&size=20&sort=createdAt,desc
POST   /api/v1/orders                 (Idempotency-Key: 9f1c...)
PATCH  /api/v1/orders/1001            { "status": "CANCELLED" }
```
1. **Nouns** for resources, plural (`/orders`), nested for ownership (`/users/42/orders`).
2. Use HTTP methods and status codes correctly.
3. **Pagination**: offset (`page`, `size`) or **cursor-based** (`?after=eyJpZCI6MTAwfQ`) for large or changing lists.
4. Filtering, sorting, field selection via query params.
5. **Versioning**: `/v1/` in the path (most common) or headers.
6. **Idempotency keys** for POSTs that create payments/orders.
7. Consistent error body: `{ "status": 400, "error": "Validation failed", "fieldErrors": {...} }`.
8. Security: HTTPS, auth (OAuth2/JWT), rate limits, input validation.
9. Long operations: return `202 Accepted` + a status URL to poll, or a webhook.

## Quick revision
- URL → DNS → TCP → TLS → HTTP → LB → app → response → render.
- TCP reliable, UDP fast. HTTP/2 multiplexing, HTTP/3 on QUIC.
- Real time: long polling < SSE (one-way) < WebSocket (two-way).
- REST: plural nouns, proper verbs/codes, pagination (cursor), versioning, idempotency keys.
