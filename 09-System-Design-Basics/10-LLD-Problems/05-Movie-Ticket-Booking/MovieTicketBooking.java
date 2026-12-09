/*
 * LLD: Movie Ticket Booking (BookMyShow-style)
 * Requirements
 *   - Cities → theatres → screens → shows; each show has a seat map.
 *   - A user selects seats; they are LOCKED for a few minutes while the user pays.
 *   - Two users must never book the same seat (concurrency!).
 *   - Payment success → BOOKED; failure or timeout → seats released.
 * Key idea: an atomic "lock seat if free" using ConcurrentHashMap.compute / putIfAbsent
 * (in a real DB: unique constraint on (show_id, seat_id) or SELECT ... FOR UPDATE / optimistic version).
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class MovieTicketBooking {

    enum SeatStatus { LOCKED, BOOKED }
    record SeatHold(String user, SeatStatus status, long lockedUntil) { }
    record Show(String id, String movie, String theatre, String time, List<String> seats) { }

    static class BookingService {
        static final long LOCK_MS = 5 * 60_000;                   // 5 minutes to pay
        final Map<String, Show> shows = new LinkedHashMap<>();
        final ConcurrentHashMap<String, SeatHold> holds = new ConcurrentHashMap<>();  // key = showId:seat
        long now = 0;                                               // fake clock

        void addShow(Show s) { shows.put(s.id(), s); }

        List<String> available(String showId) {
            List<String> free = new ArrayList<>();
            for (String seat : shows.get(showId).seats()) {
                SeatHold h = holds.get(showId + ":" + seat);
                if (h == null || (h.status() == SeatStatus.LOCKED && h.lockedUntil() <= now)) free.add(seat);
            }
            return free;
        }

        // All-or-nothing lock of several seats
        boolean lockSeats(String showId, List<String> seats, String user) {
            List<String> locked = new ArrayList<>();
            for (String seat : seats) {
                String key = showId + ":" + seat;
                SeatHold mine = new SeatHold(user, SeatStatus.LOCKED, now + LOCK_MS);
                // compute() runs atomically per key: only one thread can win a free seat
                SeatHold result = holds.compute(key, (k, existing) ->
                        (existing == null || (existing.status() == SeatStatus.LOCKED && existing.lockedUntil() <= now)) ? mine : existing);
                if (result != mine) {                               // someone else holds it → roll back my locks
                    release(showId, locked, user);
                    return false;
                }
                locked.add(seat);
            }
            return true;
        }

        // Remove only MY locks, never someone else's hold or booking
        void release(String showId, List<String> seats, String user) {
            for (String s : seats)
                holds.computeIfPresent(showId + ":" + s, (k, h) -> h.user().equals(user) && h.status() == SeatStatus.LOCKED ? null : h);
        }

        String confirm(String showId, List<String> seats, String user, boolean paymentOk) {
            for (String seat : seats) {
                SeatHold h = holds.get(showId + ":" + seat);
                if (h == null || !h.user().equals(user) || h.lockedUntil() <= now) {
                    release(showId, seats, user);
                    return "FAILED: lock expired";
                }
            }
            if (!paymentOk) { release(showId, seats, user); return "FAILED: payment declined, seats released"; }
            seats.forEach(s -> holds.put(showId + ":" + s, new SeatHold(user, SeatStatus.BOOKED, Long.MAX_VALUE)));
            return "BOOKED " + seats + " for " + user;
        }
    }

    public static void main(String[] args) throws Exception {
        BookingService service = new BookingService();
        service.addShow(new Show("S1", "Space Odyssey", "PVR Forum", "18:00", List.of("A1", "A2", "A3", "A4")));

        System.out.println("1) 100 users click seat A1 at the same moment");
        ExecutorService pool = Executors.newFixedThreadPool(16);
        AtomicInteger winners = new AtomicInteger();
        CountDownLatch start = new CountDownLatch(1);
        List<Future<?>> futures = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            String user = "user" + i;
            futures.add(pool.submit(() -> {
                start.await();
                if (service.lockSeats("S1", List.of("A1"), user)) winners.incrementAndGet();
                return null;
            }));
        }
        start.countDown();                                          // release all threads together
        for (Future<?> f : futures) f.get();
        pool.shutdown();
        System.out.println("  users who got the lock: " + winners.get());
        String winner = service.holds.get("S1:A1").user();
        System.out.println("  confirm by winner: " + service.confirm("S1", List.of("A1"), winner, true).replace(winner, "<winner>"));

        System.out.println("2) Partial conflict: Ravi wants A2+A1, A1 is already booked");
        System.out.println("  lock A2 (ok) then A1 (taken) -> " + service.lockSeats("S1", List.of("A2", "A1"), "Ravi") + ", A2 rolled back, available " + service.available("S1"));

        System.out.println("3) Lock expiry");
        System.out.println("  Neha locks A2,A3 -> " + service.lockSeats("S1", List.of("A2", "A3"), "Neha") + ", available " + service.available("S1"));
        service.now += 6 * 60_000;                                  // Neha took 6 minutes
        System.out.println("  6 min later available " + service.available("S1"));
        System.out.println("  Neha pays late -> " + service.confirm("S1", List.of("A2", "A3"), "Neha", true));

        System.out.println("4) Payment failure");
        service.lockSeats("S1", List.of("A4"), "Om");
        System.out.println("  " + service.confirm("S1", List.of("A4"), "Om", false) + ", available " + service.available("S1"));
    }
}
/* Expected output:
1) 100 users click seat A1 at the same moment
  users who got the lock: 1
  confirm by winner: BOOKED [A1] for <winner>
2) Partial conflict: Ravi wants A2+A1, A1 is already booked
  lock A2 (ok) then A1 (taken) -> false, A2 rolled back, available [A2, A3, A4]
3) Lock expiry
  Neha locks A2,A3 -> true, available [A4]
  6 min later available [A2, A3, A4]
  Neha pays late -> FAILED: lock expired
4) Payment failure
  FAILED: payment declined, seats released, available [A2, A3, A4]
*/
