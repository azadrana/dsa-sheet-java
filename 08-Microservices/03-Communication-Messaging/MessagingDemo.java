/*
 * Asynchronous messaging, Kafka style, built in memory:
 *   - A TOPIC is split into PARTITIONS. The message KEY decides the partition (same key → same partition → ordered).
 *   - CONSUMER GROUPS: every group gets every message; inside a group each partition goes to one consumer.
 *   - Delivery is AT-LEAST-ONCE, so consumers must be IDEMPOTENT (ignore duplicates).
 *   - Messages that keep failing go to a DEAD LETTER QUEUE (DLQ).
 */
import java.util.*;

public class MessagingDemo {

    record Event(String key, String type, String eventId) { }

    static class Topic {
        final List<List<Event>> partitions = new ArrayList<>();
        Topic(int count) { for (int i = 0; i < count; i++) partitions.add(new ArrayList<>()); }

        int publish(Event event) {
            int p = Math.floorMod(event.key().hashCode(), partitions.size());   // key → partition
            partitions.get(p).add(event);                                     // append-only log
            return p;
        }
    }

    // A consumer that remembers processed event ids, so a redelivered event is not processed twice
    static class IdempotentConsumer {
        final String name;
        final Set<String> processed = new HashSet<>();   // in real life: a DB table with a unique key
        final List<String> log = new ArrayList<>();
        IdempotentConsumer(String name) { this.name = name; }

        void handle(Event e) {
            if (!processed.add(e.eventId())) { log.add("skip duplicate " + e.eventId()); return; }
            log.add(e.type() + "(" + e.key() + ")");
        }
    }

    public static void main(String[] args) {
        Topic orders = new Topic(2);
        List<Event> events = List.of(
                new Event("order-1", "OrderCreated", "e1"),
                new Event("order-2", "OrderCreated", "e2"),
                new Event("order-1", "OrderPaid",    "e3"),
                new Event("order-2", "OrderPaid",    "e4"),
                new Event("order-1", "OrderShipped", "e5"));

        System.out.println("1) Publish (same key always lands in the same partition):");
        for (Event e : events) System.out.println("  " + e.eventId() + " " + e.type() + "(" + e.key() + ") -> partition " + orders.publish(e));

        System.out.println("\n2) Order inside each partition is preserved:");
        for (int p = 0; p < orders.partitions.size(); p++) {
            StringJoiner line = new StringJoiner(", ");
            for (Event e : orders.partitions.get(p)) line.add(e.type() + "(" + e.key() + ")");
            System.out.println("  partition " + p + ": " + line);
        }

        System.out.println("\n3) Two consumer groups each receive ALL events (pub/sub):");
        IdempotentConsumer email = new IdempotentConsumer("email-service");
        IdempotentConsumer analytics = new IdempotentConsumer("analytics-service");
        for (List<Event> partition : orders.partitions)
            for (Event e : partition) { email.handle(e); analytics.handle(e); }
        System.out.println("  " + email.name + " processed " + email.processed.size() + " events");
        System.out.println("  " + analytics.name + " processed " + analytics.processed.size() + " events");

        System.out.println("\n4) Broker redelivers e3 (consumer crashed before committing its offset):");
        email.handle(events.get(2));
        System.out.println("  " + email.log.get(email.log.size() - 1) + " -> customer gets only ONE 'paid' email");

        System.out.println("\n5) Poison message: retry 3 times, then send to the DLQ");
        List<Event> deadLetterQueue = new ArrayList<>();
        Event broken = new Event("order-9", "OrderPaid(bad json)", "e9");
        int attempts = 0;
        boolean done = false;
        while (!done && attempts < 3) {
            attempts++;
            System.out.println("  attempt " + attempts + ": parse error");
            done = false;                                   // always fails
        }
        deadLetterQueue.add(broken);
        System.out.println("  moved to DLQ: " + deadLetterQueue.get(0).eventId() + " (the partition keeps moving)");
    }
}
/* Expected output:
1) Publish (same key always lands in the same partition):
  e1 OrderCreated(order-1) -> partition 0
  e2 OrderCreated(order-2) -> partition 1
  e3 OrderPaid(order-1) -> partition 0
  e4 OrderPaid(order-2) -> partition 1
  e5 OrderShipped(order-1) -> partition 0

2) Order inside each partition is preserved:
  partition 0: OrderCreated(order-1), OrderPaid(order-1), OrderShipped(order-1)
  partition 1: OrderCreated(order-2), OrderPaid(order-2)

3) Two consumer groups each receive ALL events (pub/sub):
  email-service processed 5 events
  analytics-service processed 5 events

4) Broker redelivers e3 (consumer crashed before committing its offset):
  skip duplicate e3 -> customer gets only ONE 'paid' email

5) Poison message: retry 3 times, then send to the DLQ
  attempt 1: parse error
  attempt 2: parse error
  attempt 3: parse error
  moved to DLQ: e9 (the partition keeps moving)
*/
