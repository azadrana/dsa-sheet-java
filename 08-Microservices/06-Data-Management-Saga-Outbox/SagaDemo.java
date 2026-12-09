/*
 * SAGA (orchestration): a business transaction across services WITHOUT a distributed lock.
 * Each step is a LOCAL transaction in one service. If a step fails, the orchestrator runs the
 * COMPENSATING actions of the completed steps in REVERSE order.
 *
 *   Place order:  Order(PENDING) -> reserve stock -> charge payment -> Order(CONFIRMED)
 *   Failure:      payment fails -> release stock -> Order(CANCELLED)
 */
import java.util.*;

public class SagaDemo {

    interface Step {
        String name();
        void execute(Map<String, Object> ctx);      // forward action
        void compensate(Map<String, Object> ctx);   // undo action
    }

    // ----- three "services", each with its own data -----
    static class InventoryService {
        int stock = 5;
        void reserve(int qty) {
            if (qty > stock) throw new IllegalStateException("out of stock");
            stock -= qty;
        }
        void release(int qty) { stock += qty; }
    }

    static class PaymentService {
        int walletBalance;
        PaymentService(int balance) { this.walletBalance = balance; }
        void charge(int amount) {
            if (amount > walletBalance) throw new IllegalStateException("insufficient funds");
            walletBalance -= amount;
        }
        void refund(int amount) { walletBalance += amount; }
    }

    static class SagaOrchestrator {
        String run(List<Step> steps, Map<String, Object> ctx) {
            Deque<Step> done = new ArrayDeque<>();
            for (Step step : steps) {
                try {
                    step.execute(ctx);
                    done.push(step);
                    System.out.println("  [ok] " + step.name());
                } catch (RuntimeException e) {
                    System.out.println("  [fail] " + step.name() + " failed: " + e.getMessage());
                    while (!done.isEmpty()) {                 // undo in reverse order
                        Step s = done.pop();
                        s.compensate(ctx);
                        System.out.println("  [undo] compensated: " + s.name());
                    }
                    return "CANCELLED";
                }
            }
            return "CONFIRMED";
        }
    }

    static List<Step> placeOrderSteps(InventoryService inventory, PaymentService payment) {
        return List.of(
            new Step() {
                public String name() { return "reserve stock"; }
                public void execute(Map<String, Object> c) { inventory.reserve((int) c.get("qty")); }
                public void compensate(Map<String, Object> c) { inventory.release((int) c.get("qty")); }
            },
            new Step() {
                public String name() { return "charge payment"; }
                public void execute(Map<String, Object> c) { payment.charge((int) c.get("amount")); }
                public void compensate(Map<String, Object> c) { payment.refund((int) c.get("amount")); }
            },
            new Step() {
                public String name() { return "schedule delivery"; }
                public void execute(Map<String, Object> c) { /* always succeeds here */ }
                public void compensate(Map<String, Object> c) { }
            });
    }

    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService(1000);
        SagaOrchestrator orchestrator = new SagaOrchestrator();

        System.out.println("Order A: 2 items, Rs 600");
        String a = orchestrator.run(placeOrderSteps(inventory, payment), new HashMap<>(Map.of("qty", 2, "amount", 600)));
        System.out.println("  order " + a + " | stock=" + inventory.stock + " wallet=" + payment.walletBalance);

        System.out.println("\nOrder B: 1 item, Rs 700 (wallet has only Rs 400)");
        String b = orchestrator.run(placeOrderSteps(inventory, payment), new HashMap<>(Map.of("qty", 1, "amount", 700)));
        System.out.println("  order " + b + " | stock=" + inventory.stock + " wallet=" + payment.walletBalance);
    }
}
/* Expected output:
Order A: 2 items, Rs 600
  [ok] reserve stock
  [ok] charge payment
  [ok] schedule delivery
  order CONFIRMED | stock=3 wallet=400

Order B: 1 item, Rs 700 (wallet has only Rs 400)
  [ok] reserve stock
  [fail] charge payment failed: insufficient funds
  [undo] compensated: reserve stock
  order CANCELLED | stock=3 wallet=400
*/
