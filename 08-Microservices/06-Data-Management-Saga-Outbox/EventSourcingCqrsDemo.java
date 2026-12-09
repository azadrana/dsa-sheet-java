/*
 * EVENT SOURCING: store every change as an immutable EVENT; current state = replay of events.
 * CQRS: separate the WRITE model (commands → events) from the READ model (a projection built for queries).
 */
import java.util.*;

public class EventSourcingCqrsDemo {

    sealed interface Event permits Deposited, Withdrawn { String account(); int amount(); }
    record Deposited(String account, int amount) implements Event { }
    record Withdrawn(String account, int amount) implements Event { }

    // Write side: the event store (append only) + command handling with business rules
    static class EventStore {
        final List<Event> events = new ArrayList<>();
        final List<ReadModel> subscribers = new ArrayList<>();

        int balance(String account) {                       // rebuild state by replaying events
            int balance = 0;
            for (Event e : events) {
                if (!e.account().equals(account)) continue;
                balance += (e instanceof Deposited) ? e.amount() : -e.amount();
            }
            return balance;
        }

        void handleWithdraw(String account, int amount) {   // a COMMAND
            if (balance(account) < amount) {
                System.out.println("  rejected: withdraw " + amount + " from " + account + " (insufficient balance)");
                return;
            }
            append(new Withdrawn(account, amount));
        }

        void append(Event e) {
            events.add(e);
            subscribers.forEach(s -> s.on(e));              // publish to read models (async in real life)
        }
    }

    // Read side: a denormalized view optimized for one query ("top balances")
    static class ReadModel {
        final Map<String, Integer> balances = new TreeMap<>();
        void on(Event e) {
            balances.merge(e.account(), (e instanceof Deposited) ? e.amount() : -e.amount(), Integer::sum);
        }
    }

    public static void main(String[] args) {
        EventStore store = new EventStore();
        ReadModel view = new ReadModel();
        store.subscribers.add(view);

        store.append(new Deposited("alice", 500));
        store.append(new Deposited("bob", 300));
        store.handleWithdraw("alice", 200);
        store.handleWithdraw("bob", 1000);
        store.append(new Deposited("alice", 50));

        System.out.println("  event log:");
        for (int i = 0; i < store.events.size(); i++) System.out.println("    " + (i + 1) + ". " + store.events.get(i));
        System.out.println("  alice balance (replayed) = " + store.balance("alice"));
        System.out.println("  read model (query side)  = " + view.balances);

        // Time travel / audit: state after the first 3 events only
        EventStore past = new EventStore();
        store.events.subList(0, 3).forEach(past::append);
        System.out.println("  alice balance after event 3 = " + past.balance("alice"));
    }
}
/* Expected output:
  rejected: withdraw 1000 from bob (insufficient balance)
  event log:
    1. Deposited[account=alice, amount=500]
    2. Deposited[account=bob, amount=300]
    3. Withdrawn[account=alice, amount=200]
    4. Deposited[account=alice, amount=50]
  alice balance (replayed) = 350
  read model (query side)  = {alice=350, bob=300}
  alice balance after event 3 = 300
*/
