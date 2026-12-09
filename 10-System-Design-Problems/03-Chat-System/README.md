# 03 · Chat System (WhatsApp / Messenger-like)

## 1. Requirements
**Functional**
- 1-to-1 and group chat (up to ~500 members), online/last-seen presence, delivery receipts (sent ✓, delivered ✓✓, read).
- Offline users get messages when they reconnect (+ push notification). Media (images/video) sharing. Message history across devices.

**Non-functional**
- Real-time (< 200 ms delivery when online), **no message loss**, **per-chat ordering**, high availability, end-to-end encryption.

## 2. Estimation
- 500 M DAU × 40 messages/day = 20 B messages/day ≈ **230k messages/s** (peak ~500k).
- 100 bytes per text → 2 TB/day of text (media stored separately in object storage).
- ~100 M concurrent connections → at ~50k–100k connections per gateway server → ~1,000–2,000 chat servers.

## 3. Connection protocol
**WebSocket** (persistent, full-duplex) between the app and a **chat gateway**. HTTP for everything else (login, media upload, history).
Long polling as a fallback.

## 4. High-level design
```mermaid
flowchart LR
    A[User A app] <-->|WebSocket| G1[Chat Gateway 1]
    B[User B app] <-->|WebSocket| G2[Chat Gateway 2]
    G1 --> MS[Message Service]
    MS --> SEQ[Sequence / ID service]
    MS --> DB[(Message store<br/>Cassandra: chat_id, msg_id)]
    MS --> SR[(Session registry<br/>Redis: user → gateway)]
    MS -->|route| G2
    MS -->|user offline| PN[Push Notification Service<br/>APNs / FCM]
    G1 --> PR[Presence Service<br/>heartbeats → Redis]
    A -->|upload| OS[(Object storage + CDN)]
```

## 5. Message flow (A → B)
1. A sends `{clientMsgId, chatId, text}` over its WebSocket to Gateway 1.
2. Message Service assigns a **server message id** (Snowflake or a per-chat sequence), **persists** it, then acks A (**✓ sent**).
3. Looks up B's gateway in the **session registry** (Redis `user → gateway`).
4. Online → forwards to Gateway 2 → B's device → B acks → **✓✓ delivered** sent back to A.
5. Offline → stored as undelivered + **push notification**; when B reconnects it syncs: "give me messages after my last msg id".

## 6. Data model
```
messages(chat_id, message_id, sender_id, body, type, created_at)   PRIMARY KEY ((chat_id), message_id)   -- Cassandra
chats(chat_id, type, members...)          user_chats(user_id, chat_id, last_read_message_id)
```
Partition by `chat_id` → one chat's messages are together, sorted by `message_id` → fast "load latest 50" and "messages after id X".
Wide-column stores fit: huge write volume, simple access patterns, horizontal scale.

## 7. Deep dives
- **Ordering**: per-chat increasing ids assigned by the server (not client clocks); clients sort by id.
- **No loss / duplicates**: persist before ack; client retries with the same `clientMsgId` → server dedupes (idempotent).
- **Group chat**: small groups → fan-out on write (deliver to each member's gateway); very large channels → members pull.
- **Presence**: heartbeat every ~30 s → Redis key with TTL; presence changes published only to friends who are online (throttled).
- **Multi-device**: each device has its own connection and cursor (`last_synced_message_id`).
- **E2E encryption** (Signal protocol): server stores only ciphertext; keys live on devices.
- **Media**: upload directly to object storage with a pre-signed URL; the message contains the URL/thumbnail.
- **Gateway failure**: clients reconnect to another gateway (LB) and resync from their last id.

## Quick revision
WebSocket gateways + session registry (user → gateway) + persist-then-ack + per-chat ordered ids in Cassandra + push for offline + presence via heartbeat TTL + media in object storage.
