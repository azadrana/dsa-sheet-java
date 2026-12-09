/*
 * Behavioral patterns: HOW objects communicate / share responsibilities
 *   Strategy, Observer, Template Method, Chain of Responsibility, Command, State
 */
import java.util.*;
import java.util.function.*;

public class BehavioralPatterns {

    // ---------- 1. Strategy: swap an algorithm at runtime ----------
    interface DiscountStrategy { double apply(double amount); }
    static class NoDiscount implements DiscountStrategy { public double apply(double a) { return a; } }
    static class FestiveDiscount implements DiscountStrategy { public double apply(double a) { return a * 0.8; } }
    static class Checkout {
        private DiscountStrategy strategy = new NoDiscount();
        void setStrategy(DiscountStrategy strategy) { this.strategy = strategy; }
        double total(double amount) { return strategy.apply(amount); }
    }

    // ---------- 2. Observer: notify all subscribers when something changes ----------
    interface StockListener { void onPriceChange(String stock, double price); }
    static class StockTicker {
        private final List<StockListener> listeners = new ArrayList<>();
        void subscribe(StockListener l) { listeners.add(l); }
        void updatePrice(String stock, double price) {
            for (StockListener l : listeners) l.onPriceChange(stock, price);   // push to everyone
        }
    }

    // ---------- 3. Template Method: fixed skeleton, children fill in the steps ----------
    static abstract class DataExporter {
        final String export() {                         // the template (final = order can't change)
            return readData() + " -> " + format() + " -> saved";
        }
        String readData() { return "read rows"; }       // common step
        abstract String format();                       // varying step
    }
    static class CsvExporter extends DataExporter { String format() { return "CSV"; } }
    static class PdfExporter extends DataExporter { String format() { return "PDF"; } }

    // ---------- 4. Chain of Responsibility: pass a request along handlers until one handles it ----------
    static abstract class SupportHandler {
        private SupportHandler next;
        SupportHandler linkWith(SupportHandler next) { this.next = next; return next; }
        String handle(int severity) {
            if (canHandle(severity)) return getClass().getSimpleName() + " handled severity " + severity;
            if (next == null) return "nobody could handle " + severity;
            return next.handle(severity);
        }
        abstract boolean canHandle(int severity);
    }
    static class Bot extends SupportHandler { boolean canHandle(int s) { return s <= 1; } }
    static class Agent extends SupportHandler { boolean canHandle(int s) { return s <= 3; } }
    static class Engineer extends SupportHandler { boolean canHandle(int s) { return s <= 5; } }

    // ---------- 5. Command: wrap a request as an object (undo, queues, logging) ----------
    static class TextEditor {
        StringBuilder text = new StringBuilder();
        Deque<Runnable> undoStack = new ArrayDeque<>();
        void type(String words) {
            text.append(words);
            undoStack.push(() -> text.setLength(text.length() - words.length()));  // the undo command
        }
        void undo() { if (!undoStack.isEmpty()) undoStack.pop().run(); }
    }

    // ---------- 6. State: behaviour changes with the object's internal state ----------
    enum OrderState {
        NEW { OrderState next() { return PAID; } },
        PAID { OrderState next() { return SHIPPED; } },
        SHIPPED { OrderState next() { return DELIVERED; } },
        DELIVERED { OrderState next() { return this; } };
        abstract OrderState next();
    }

    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        System.out.println(checkout.total(1000));                   // 1000.0
        checkout.setStrategy(new FestiveDiscount());
        System.out.println(checkout.total(1000));                   // 800.0
        checkout.setStrategy(amount -> amount - 50);                // lambdas make strategies one-liners
        System.out.println(checkout.total(1000));                   // 950.0

        StockTicker ticker = new StockTicker();
        List<String> alerts = new ArrayList<>();
        ticker.subscribe((s, p) -> alerts.add("mobile app: " + s + "=" + p));
        ticker.subscribe((s, p) -> { if (p > 2500) alerts.add("email: " + s + " crossed 2500"); });
        ticker.updatePrice("TCS", 2600);
        System.out.println(alerts);                                 // [mobile app: TCS=2600.0, email: TCS crossed 2500]

        System.out.println(new CsvExporter().export());             // read rows -> CSV -> saved
        System.out.println(new PdfExporter().export());             // read rows -> PDF -> saved

        SupportHandler chain = new Bot();
        chain.linkWith(new Agent()).linkWith(new Engineer());
        System.out.println(chain.handle(1));                        // Bot handled severity 1
        System.out.println(chain.handle(3));                        // Agent handled severity 3
        System.out.println(chain.handle(9));                        // nobody could handle 9

        TextEditor editor = new TextEditor();
        editor.type("Hello");
        editor.type(" World");
        editor.undo();
        System.out.println(editor.text);                            // Hello

        OrderState state = OrderState.NEW;
        StringBuilder path = new StringBuilder(state.name());
        while (state != OrderState.DELIVERED) {
            state = state.next();
            path.append(" -> ").append(state);
        }
        System.out.println(path);                                   // NEW -> PAID -> SHIPPED -> DELIVERED
    }
}
