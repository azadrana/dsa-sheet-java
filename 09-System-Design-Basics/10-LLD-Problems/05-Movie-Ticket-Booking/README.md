# LLD 05 · Movie Ticket Booking (BookMyShow-style)

Code: [`MovieTicketBooking.java`](MovieTicketBooking.java) · Run: `java MovieTicketBooking.java`

## Requirements
- Browse city → movie → theatre → show; see the seat map.
- Select seats → **temporarily locked** (e.g. 5 minutes) while paying.
- **No double booking** even when thousands click the same seat.
- Payment success → BOOKED; failure or timeout → seats released.

## Entities
```mermaid
classDiagram
    City "1" --> "*" Theatre
    Theatre "1" --> "*" Screen
    Screen "1" --> "*" Show
    Show --> Movie
    Show "1" --> "*" ShowSeat
    Booking --> "*" ShowSeat
    Booking --> Payment
    class ShowSeat { showId; seatId; status: FREE/LOCKED/BOOKED; lockedBy; lockedUntil }
```
The demo keeps only what matters for the hard part: `Show` + seat holds.

## The concurrency problem
100 users press seat A1 at the same moment. A naive "check free → then mark locked" lets several pass the check (race condition).

**In memory**: `ConcurrentHashMap.compute(key, ...)` runs atomically per key, so exactly one thread wins (the demo proves it with 100 threads).
**In a database**:
1. `INSERT INTO seat_lock(show_id, seat_id, user, expires_at)` with a **unique key** on (show_id, seat_id). The second insert fails.
2. Or `UPDATE show_seat SET status='LOCKED', user=? WHERE show_id=? AND seat_id=? AND status='FREE'`. 1 row updated = you won, 0 = taken (atomic conditional update).
3. Or a **Redis** `SET seat:S1:A1 user NX PX 300000` (set-if-absent with TTL). Expiry is automatic.

## Other design points
- **All-or-nothing** for multiple seats: if any seat fails, roll back the ones already locked (demo scenario 2).
- **Lock expiry**: expired locks are treated as free; a background job (or Redis TTL) cleans them.
- `release()` removes only *your own* LOCKED holds, never another user's booking.
- Payment is idempotent (idempotency key = booking id) so retries don't double charge.

## Follow-ups
- Seat map caching (read heavy) with short TTL; invalidate on booking.
- Pricing by seat category and show time (Strategy).
- Notifications after booking (async via queue).
