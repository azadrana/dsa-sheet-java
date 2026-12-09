# 07 · Notification System

## 1. Requirements
**Functional**: send notifications via **push (iOS/Android), SMS, email, in-app**; triggered by services (order shipped) or campaigns (marketing to millions); user preferences/opt-out; templates; scheduling.
**Non-functional**: reliable (no lost critical notifications such as OTPs), no duplicates spam, scalable to millions per minute for campaigns, low latency for transactional messages, extensible to new channels.

## 2. Estimation
- 10 M push + 1 M SMS + 5 M email per day normally; campaigns spike to **millions in minutes** → must queue and throttle.

## 3. High-level design
```mermaid
flowchart LR
    S1[Order Service] --> NS[Notification Service API]
    S2[Marketing / Scheduler] --> NS
    NS --> V[Validate, dedupe,<br/>preferences, rate limit,<br/>render template]
    V --> PDB[(User prefs + device tokens)]
    V --> QP[(Push queue)]
    V --> QS[(SMS queue)]
    V --> QE[(Email queue)]
    QP --> WP[Push workers] --> APNS[APNs / FCM]
    QS --> WS[SMS workers] --> SMSP[SMS providers]
    QE --> WE[Email workers] --> ESP[Email provider SES/SendGrid]
    WP & WS & WE --> LOG[(Notification log / status)]
    WP & WS & WE -->|failed| RQ[(Retry queue + DLQ)]
```

## 4. Key components
- **API**: `POST /notifications { userId, type: ORDER_SHIPPED, channels?, data, idempotencyKey, priority }`.
- **Preferences**: per user, per category, per channel (marketing email off, transactional on), quiet hours, locale.
- **Templates**: `"Hi {{name}}, your order {{orderId}} has shipped"` per channel and language.
- **Separate queues per channel and priority**: an OTP must never wait behind a 10 M marketing email batch.
- **Workers** call third-party providers; scale horizontally per queue.

## 5. Deep dives
- **Reliability**: persist the request before enqueueing; at-least-once processing; retry with exponential backoff; DLQ after max attempts; **fallback channel** (push failed → SMS for critical messages); multiple providers per channel for failover.
- **Deduplication**: idempotency key per event (`orderId+type`) stored with a TTL → skip repeats.
- **Rate limiting**: per user (no spam: max N marketing messages/day) and per provider (respect their API limits).
- **Campaigns**: a scheduler expands segments in batches and throttles the send rate.
- **Device tokens**: refresh on app start; remove tokens the providers report as invalid.
- **Tracking**: delivered / opened / clicked events (provider callbacks/webhooks) → analytics.
- **In-app notifications**: store in a DB per user + real-time delivery over WebSocket/SSE; unread counts in Redis.

## Quick revision
API → validate/preferences/dedupe/template → per-channel, per-priority queues → workers → providers. Retries + DLQ + fallback channels + idempotency keys + rate limits.
