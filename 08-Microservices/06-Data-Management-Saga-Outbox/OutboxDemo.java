/*
 * The DUAL-WRITE problem and the TRANSACTIONAL OUTBOX pattern.
 *
 * Problem: "save order to DB" and "publish OrderCreated to Kafka" are two different systems.
 *          If the app crashes between them, the DB and the other services disagree.
 * Outbox:  write the order AND the event into the SAME database in ONE local transaction.
 *          A separate relay (poller or CDC like Debezium) reads the outbox table and publishes.
 *          -> at-least-once delivery, so consumers must be idempotent.
 */
import java.util.*;

public class OutboxDemo {

    // A tiny "database" with a transaction: changes are applied only on commit
    static class Database {
        final List<String> orders = new ArrayList<>();
        final List<String> outbox = new ArrayList<>();          // pending events

        void transaction(Runnable work, List<String> newOrders, List<String> newEvents, boolean crashBeforeCommit) {
            work.run();
            if (crashBeforeCommit) { System.out.println("  !! crash before commit -> nothing saved (atomic)"); return; }
            orders.addAll(newOrders);                            // commit: both or neither
            outbox.addAll(newEvents);
        }
    }

    static class Broker { final List<String> published = new ArrayList<>(); }

    // Relay: publishes outbox rows, then deletes them. A crash after publish -> republish (duplicate).
    static void relay(Database db, Broker broker, boolean crashAfterPublish) {
        for (Iterator<String> it = db.outbox.iterator(); it.hasNext(); ) {
            String event = it.next();
            broker.published.add(event);
            if (crashAfterPublish) { System.out.println("  !! relay crashed after publishing " + event + " (row not deleted)"); return; }
            it.remove();
        }
    }

    public static void main(String[] args) {
        System.out.println("1) Dual write WITHOUT outbox: DB saved, then crash before publishing");
        List<String> dbOrders = new ArrayList<>(List.of("order-1"));
        List<String> kafka = new ArrayList<>();                  // crash happened -> never published
        System.out.println("  DB orders=" + dbOrders + ", published events=" + kafka + "  <- inconsistent!");

        System.out.println("\n2) With outbox: order + event in one transaction");
        Database db = new Database();
        Broker broker = new Broker();
        db.transaction(() -> { }, List.of("order-1"), List.of("OrderCreated(order-1)"), false);
        db.transaction(() -> { }, List.of("order-2"), List.of("OrderCreated(order-2)"), true);
        System.out.println("  DB orders=" + db.orders + ", outbox=" + db.outbox);

        System.out.println("\n3) Relay publishes, but crashes before deleting the row");
        relay(db, broker, true);
        System.out.println("  relay restarts...");
        relay(db, broker, false);
        System.out.println("  published=" + broker.published + " (duplicate -> consumers dedupe by event id)");
        System.out.println("  outbox=" + db.outbox);
    }
}
/* Expected output:
1) Dual write WITHOUT outbox: DB saved, then crash before publishing
  DB orders=[order-1], published events=[]  <- inconsistent!

2) With outbox: order + event in one transaction
  !! crash before commit -> nothing saved (atomic)
  DB orders=[order-1], outbox=[OrderCreated(order-1)]

3) Relay publishes, but crashes before deleting the row
  !! relay crashed after publishing OrderCreated(order-1) (row not deleted)
  relay restarts...
  published=[OrderCreated(order-1), OrderCreated(order-1)] (duplicate -> consumers dedupe by event id)
  outbox=[]
*/
