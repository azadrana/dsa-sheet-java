/*
 * LLD: Vending Machine
 * Requirements
 *   - Select a product, insert coins/notes, get the product and change.
 *   - Cancel returns the inserted money. Out-of-stock and insufficient money are handled.
 *   - Change is returned with the fewest coins (greedy works for Indian denominations).
 * Pattern: STATE. The machine behaves differently in Idle / ProductSelected / Paid states,
 * and each state decides what each action means (no giant if-else on a status field).
 */
import java.util.*;

public class VendingMachine {

    record Product(String code, String name, int price) { }

    interface State {
        default void select(VendingMachine m, String code) { System.out.println("  [" + name() + "] cannot select now"); }
        default void insert(VendingMachine m, int amount)  { System.out.println("  [" + name() + "] insert rejected, returning Rs " + amount); }
        default void cancel(VendingMachine m)              { System.out.println("  [" + name() + "] nothing to cancel"); }
        String name();
    }

    static class IdleState implements State {
        public String name() { return "Idle"; }
        public void select(VendingMachine m, String code) {
            Product p = m.products.get(code);
            if (p == null) { System.out.println("  invalid code " + code); return; }
            if (m.stock.getOrDefault(code, 0) == 0) { System.out.println("  " + p.name() + " is out of stock"); return; }
            m.selected = p;
            System.out.println("  selected " + p.name() + " (Rs " + p.price() + ")");
            m.state = new HasSelectionState();
        }
    }

    static class HasSelectionState implements State {
        public String name() { return "HasSelection"; }
        public void insert(VendingMachine m, int amount) {
            if (!VendingMachine.DENOMINATIONS.contains(amount)) { System.out.println("  Rs " + amount + " not accepted"); return; }
            m.balance += amount;
            System.out.println("  inserted Rs " + amount + ", balance Rs " + m.balance);
            if (m.balance >= m.selected.price()) m.dispense();
        }
        public void cancel(VendingMachine m) {
            System.out.println("  cancelled, refund " + m.change(m.balance));
            m.reset();
        }
    }

    static final List<Integer> DENOMINATIONS = List.of(100, 50, 20, 10, 5, 2, 1);

    final Map<String, Product> products = new LinkedHashMap<>();
    final Map<String, Integer> stock = new HashMap<>();
    State state = new IdleState();
    Product selected;
    int balance;

    void load(Product p, int qty) { products.put(p.code(), p); stock.merge(p.code(), qty, Integer::sum); }

    void dispense() {
        stock.merge(selected.code(), -1, Integer::sum);
        int changeAmount = balance - selected.price();
        System.out.println("  >> dispensed " + selected.name() + (changeAmount > 0 ? ", change " + change(changeAmount) : ""));
        reset();
    }

    String change(int amount) {                 // greedy: largest denomination first
        List<String> parts = new ArrayList<>();
        for (int d : DENOMINATIONS) {
            int count = amount / d;
            if (count > 0) { parts.add(count + "x" + d); amount -= count * d; }
        }
        return parts.isEmpty() ? "none" : String.join(" + ", parts);
    }

    void reset() { selected = null; balance = 0; state = new IdleState(); }

    // public API just delegates to the current state
    void select(String code) { state.select(this, code); }
    void insert(int amount)  { state.insert(this, amount); }
    void cancel()            { state.cancel(this); }

    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();
        vm.load(new Product("A1", "Chips", 20), 2);
        vm.load(new Product("A2", "Cold drink", 45), 1);
        vm.load(new Product("A3", "Chocolate", 35), 0);

        System.out.println("1) Buy cold drink with a 50 note");
        vm.select("A2"); vm.insert(50);
        System.out.println("2) Money before selecting");
        vm.insert(10);
        System.out.println("3) Out of stock items");
        vm.select("A3"); vm.select("A2");
        System.out.println("4) Pay in parts, then get change");
        vm.select("A1"); vm.insert(5); vm.insert(10); vm.insert(7); vm.insert(10);
        System.out.println("5) Cancel after inserting money");
        vm.select("A1"); vm.insert(10); vm.insert(5); vm.cancel();
        System.out.println("stock left: Chips=" + vm.stock.get("A1") + ", Cold drink=" + vm.stock.get("A2"));
    }
}
/* Expected output:
1) Buy cold drink with a 50 note
  selected Cold drink (Rs 45)
  inserted Rs 50, balance Rs 50
  >> dispensed Cold drink, change 1x5
2) Money before selecting
  [Idle] insert rejected, returning Rs 10
3) Out of stock items
  Chocolate is out of stock
  Cold drink is out of stock
4) Pay in parts, then get change
  selected Chips (Rs 20)
  inserted Rs 5, balance Rs 5
  inserted Rs 10, balance Rs 15
  Rs 7 not accepted
  inserted Rs 10, balance Rs 25
  >> dispensed Chips, change 1x5
5) Cancel after inserting money
  selected Chips (Rs 20)
  inserted Rs 10, balance Rs 10
  inserted Rs 5, balance Rs 15
  cancelled, refund 1x10 + 1x5
stock left: Chips=1, Cold drink=0
*/
