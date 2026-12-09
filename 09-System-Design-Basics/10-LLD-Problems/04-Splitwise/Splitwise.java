/*
 * LLD: Splitwise (expense sharing)
 * Requirements
 *   - Users add expenses paid by one person and split EQUALLY, by EXACT amounts, or by PERCENT.
 *   - Show each user's net balance and who owes whom.
 *   - "Simplify debts": settle everything with the minimum number of transactions (greedy on net balances).
 * Patterns: Strategy (split types), amounts stored in paise (integers) to avoid floating-point errors.
 */
import java.util.*;

public class Splitwise {

    // Strategy: how an amount is divided among participants
    interface SplitStrategy { Map<String, Long> split(long amount, List<String> users, List<Long> values); }

    static class EqualSplit implements SplitStrategy {
        public Map<String, Long> split(long amount, List<String> users, List<Long> ignored) {
            Map<String, Long> shares = new LinkedHashMap<>();
            long each = amount / users.size(), remainder = amount % users.size();
            for (int i = 0; i < users.size(); i++) shares.put(users.get(i), each + (i < remainder ? 1 : 0));  // spread leftover paise
            return shares;
        }
    }

    static class ExactSplit implements SplitStrategy {
        public Map<String, Long> split(long amount, List<String> users, List<Long> exact) {
            if (exact.stream().mapToLong(Long::longValue).sum() != amount) throw new IllegalArgumentException("exact amounts must add up to total");
            Map<String, Long> shares = new LinkedHashMap<>();
            for (int i = 0; i < users.size(); i++) shares.put(users.get(i), exact.get(i));
            return shares;
        }
    }

    static class PercentSplit implements SplitStrategy {
        public Map<String, Long> split(long amount, List<String> users, List<Long> percents) {
            if (percents.stream().mapToLong(Long::longValue).sum() != 100) throw new IllegalArgumentException("percents must add up to 100");
            Map<String, Long> shares = new LinkedHashMap<>();
            long given = 0;
            for (int i = 0; i < users.size(); i++) {
                long share = (i == users.size() - 1) ? amount - given : amount * percents.get(i) / 100;   // last one takes rounding
                shares.put(users.get(i), share);
                given += share;
            }
            return shares;
        }
    }

    // net balance: positive = others owe you, negative = you owe
    private final Map<String, Long> balance = new TreeMap<>();

    void addExpense(String description, String paidBy, long amountRupees, List<String> users, SplitStrategy strategy, List<Long> values) {
        long paise = amountRupees * 100;
        Map<String, Long> shares = strategy.split(paise, users, values);
        balance.merge(paidBy, paise, Long::sum);                     // payer gave the money
        shares.forEach((user, share) -> balance.merge(user, -share, Long::sum));   // everyone owes their share
        System.out.println(description + ": " + paidBy + " paid Rs " + amountRupees + ", shares " + format(shares));
    }

    // Greedy: biggest debtor pays biggest creditor, repeat → at most (n - 1) transactions
    List<String> simplify() {
        PriorityQueue<Map.Entry<String, Long>> creditors = new PriorityQueue<>((a, b) -> Long.compare(b.getValue(), a.getValue()));
        PriorityQueue<Map.Entry<String, Long>> debtors = new PriorityQueue<>((a, b) -> Long.compare(a.getValue(), b.getValue()));
        balance.forEach((u, b) -> {
            if (b > 0) creditors.add(new AbstractMap.SimpleEntry<>(u, b));
            if (b < 0) debtors.add(new AbstractMap.SimpleEntry<>(u, b));
        });
        List<String> payments = new ArrayList<>();
        while (!creditors.isEmpty() && !debtors.isEmpty()) {
            Map.Entry<String, Long> c = creditors.poll(), d = debtors.poll();
            long amount = Math.min(c.getValue(), -d.getValue());
            payments.add(d.getKey() + " pays " + c.getKey() + " Rs " + rupees(amount));
            if (c.getValue() - amount > 0) creditors.add(new AbstractMap.SimpleEntry<>(c.getKey(), c.getValue() - amount));
            if (d.getValue() + amount < 0) debtors.add(new AbstractMap.SimpleEntry<>(d.getKey(), d.getValue() + amount));
        }
        return payments;
    }

    static String rupees(long paise) {
        String sign = paise < 0 ? "-" : "";
        long abs = Math.abs(paise);
        return sign + (abs % 100 == 0 ? String.valueOf(abs / 100) : String.format("%d.%02d", abs / 100, abs % 100));
    }
    static String format(Map<String, Long> m) {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        m.forEach((k, v) -> sj.add(k + "=" + rupees(v)));
        return sj.toString();
    }

    public static void main(String[] args) {
        Splitwise app = new Splitwise();
        List<String> all = List.of("Amit", "Bina", "Chetan", "Divya");
        app.addExpense("Dinner", "Amit", 1000, all, new EqualSplit(), List.of());
        app.addExpense("Cab", "Bina", 100, List.of("Amit", "Bina", "Chetan"), new EqualSplit(), List.of());
        app.addExpense("Shopping", "Chetan", 900, List.of("Chetan", "Divya"), new ExactSplit(), List.of(30000L, 60000L));
        app.addExpense("Hotel", "Divya", 2000, all, new PercentSplit(), List.of(40L, 20L, 20L, 20L));

        System.out.println("\nNet balances (+ gets back, - owes): " + format(app.balance));
        System.out.println("Simplified settlement:");
        app.simplify().forEach(p -> System.out.println("  " + p));
    }
}
/* Expected output:
Dinner: Amit paid Rs 1000, shares {Amit=250, Bina=250, Chetan=250, Divya=250}
Cab: Bina paid Rs 100, shares {Amit=33.34, Bina=33.33, Chetan=33.33}
Shopping: Chetan paid Rs 900, shares {Chetan=300, Divya=600}
Hotel: Divya paid Rs 2000, shares {Amit=800, Bina=400, Chetan=400, Divya=400}

Net balances (+ gets back, - owes): {Amit=-83.34, Bina=-583.33, Chetan=-83.33, Divya=750}
Simplified settlement:
  Bina pays Divya Rs 583.33
  Amit pays Divya Rs 83.34
  Chetan pays Divya Rs 83.33
*/
