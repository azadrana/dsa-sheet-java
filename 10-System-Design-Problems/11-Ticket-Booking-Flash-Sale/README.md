# 11 · Ticket Booking / Flash Sale (BookMyShow, IRCTC Tatkal, Big Billion Day-like)

LLD version with working seat-lock code: [Movie Ticket Booking](../../09-System-Design-Basics/10-LLD-Problems/05-Movie-Ticket-Booking/)

## 1. Requirements
**Functional**: browse events/shows and seat maps; select seats → temporary hold (e.g. 10 min) → pay → booked; or buy limited-stock items in a flash sale.
**Non-functional**: **no overselling / double booking**, survive huge spikes (100× normal traffic when sales open), fair to users, browse traffic shouldn't take down booking.

## 2. Estimation (flash sale)
- 10 M users hit "Buy" at 12:00 for 100k items → reads explode for seconds; actual writes are bounded by stock (100k).

## 3. High-level design
```mermaid
flowchart LR
    U[Users] --> CDN[CDN: static pages,<br/>event details]
    U --> WR[Virtual waiting room<br/>queue + tokens]
    WR --> GW[API Gateway<br/>rate limit, bot protection]
    GW --> INV[Inventory / Seat Service]
    INV --> R[(Redis: seat holds with TTL,<br/>stock counters)]
    INV --> DB[(Bookings DB<br/>unique show_id+seat_id)]
    GW --> BK[Booking Service] --> PAY[Payment Service]
    PAY -->|success / fail / timeout| BK
    BK -->|release on fail / expiry| INV
```

## 4. Preventing double booking
1. **Hold**: `SET hold:{show}:{seat} {user} NX EX 600` in Redis (atomic set-if-absent with expiry), or a conditional DB update `... WHERE status='AVAILABLE'`.
2. **Book**: in the DB, insert the booking with a **unique constraint (show_id, seat_id)**. The database is the final guard.
3. Multi-seat selection is **all-or-nothing** (roll back holds that succeeded if one fails).
4. Holds expire automatically (TTL) if payment never completes.

## 5. Flash-sale stock (no seat map)
- Pre-load stock into Redis: `DECR stock:item42` (atomic); if the result < 0 → `INCR` back and reply "sold out". Only winners proceed to create orders (async via queue), so the DB sees ~100k writes instead of 10 M.
- Or a Lua script that checks per-user limits and stock in one atomic step.

## 6. Handling the spike
- **Virtual waiting room**: admit users at a controlled rate (tokens), show queue position; protects the backend and is fair (FIFO).
- **Static content on CDN**; cache seat maps for a few seconds (stale is OK for display, the hold step is authoritative).
- **Rate limiting + bot detection + CAPTCHA**.
- **Async order creation**: winners get a reservation token immediately; order + payment processed through a queue.
- Pre-scale servers before the sale; load test beforehand.

## 7. Payment integration
Hold → payment (idempotency key = booking id) → confirm. Payment fails or times out → release seats (compensation). Webhook arrives after the hold expired → refund automatically.

## Quick revision
Waiting room + CDN + rate limits absorb the spike; Redis atomic holds (SET NX EX) / DECR stock; DB unique constraint as the final guard; all-or-nothing multi-seat holds; TTL expiry; idempotent payment and compensation.
