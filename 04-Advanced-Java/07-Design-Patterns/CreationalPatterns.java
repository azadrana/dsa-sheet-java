/*
 * Creational patterns: HOW objects are created
 *   Singleton, Factory Method, Abstract Factory, Builder, Prototype
 */
import java.util.*;

public class CreationalPatterns {

    // ---------- 1. Singleton: exactly ONE instance ----------
    // a) Eager: created at class load (thread-safe, simple)
    static class EagerConfig {
        private static final EagerConfig INSTANCE = new EagerConfig();
        private EagerConfig() { }                       // nobody else can call new
        static EagerConfig getInstance() { return INSTANCE; }
    }

    // b) Lazy, thread-safe with double-checked locking (volatile is required!)
    static class LazyConnectionPool {
        private static volatile LazyConnectionPool instance;
        private LazyConnectionPool() { }
        static LazyConnectionPool getInstance() {
            if (instance == null) {                     // 1st check: no locking once created
                synchronized (LazyConnectionPool.class) {
                    if (instance == null) {             // 2nd check: only one thread creates it
                        instance = new LazyConnectionPool();
                    }
                }
            }
            return instance;
        }
    }

    // c) Bill Pugh holder: lazy + thread-safe, no synchronization (the class loader guarantees it)
    static class Logger {
        private Logger() { }
        private static class Holder { static final Logger INSTANCE = new Logger(); }
        static Logger getInstance() { return Holder.INSTANCE; }
    }

    // d) Enum singleton: also safe against reflection and serialization (Effective Java's choice)
    enum AppSettings {
        INSTANCE;
        private String theme = "light";
        String theme() { return theme; }
        void setTheme(String theme) { this.theme = theme; }
    }

    // ---------- 2. Factory Method: one place decides WHICH class to create ----------
    interface Notification { String send(String message); }
    static class EmailNotification implements Notification { public String send(String m) { return "Email: " + m; } }
    static class SmsNotification implements Notification { public String send(String m) { return "SMS: " + m; } }
    static class PushNotification implements Notification { public String send(String m) { return "Push: " + m; } }

    static class NotificationFactory {
        static Notification create(String channel) {
            return switch (channel.toLowerCase()) {
                case "email" -> new EmailNotification();
                case "sms" -> new SmsNotification();
                case "push" -> new PushNotification();
                default -> throw new IllegalArgumentException("Unknown channel: " + channel);
            };
        }
    }

    // ---------- 3. Abstract Factory: families of related objects ----------
    interface Button { String render(); }
    interface Checkbox { String render(); }
    interface UiFactory { Button button(); Checkbox checkbox(); }

    static class LightFactory implements UiFactory {
        public Button button() { return () -> "[light button]"; }
        public Checkbox checkbox() { return () -> "[light checkbox]"; }
    }
    static class DarkFactory implements UiFactory {
        public Button button() { return () -> "[dark button]"; }
        public Checkbox checkbox() { return () -> "[dark checkbox]"; }
    }

    // ---------- 4. Builder: many optional parameters, readable construction ----------
    static class Pizza {
        private final String size;              // required
        private final boolean cheese, olives, mushrooms;   // optional

        private Pizza(Builder b) {
            this.size = b.size;
            this.cheese = b.cheese;
            this.olives = b.olives;
            this.mushrooms = b.mushrooms;
        }

        @Override public String toString() {
            return size + " pizza" + (cheese ? " +cheese" : "") + (olives ? " +olives" : "") + (mushrooms ? " +mushrooms" : "");
        }

        static class Builder {
            private final String size;
            private boolean cheese, olives, mushrooms;
            Builder(String size) { this.size = size; }
            Builder cheese() { this.cheese = true; return this; }      // return this -> chaining
            Builder olives() { this.olives = true; return this; }
            Builder mushrooms() { this.mushrooms = true; return this; }
            Pizza build() { return new Pizza(this); }
        }
    }

    // ---------- 5. Prototype: copy an existing object instead of building from scratch ----------
    static class Document {
        String title;
        List<String> sections;
        Document(String title, List<String> sections) { this.title = title; this.sections = sections; }
        Document copy() { return new Document(title, new ArrayList<>(sections)); }   // deep copy
    }

    public static void main(String[] args) {
        System.out.println(EagerConfig.getInstance() == EagerConfig.getInstance());               // true
        System.out.println(LazyConnectionPool.getInstance() == LazyConnectionPool.getInstance()); // true
        System.out.println(Logger.getInstance() == Logger.getInstance());                         // true
        AppSettings.INSTANCE.setTheme("dark");
        System.out.println(AppSettings.INSTANCE.theme());                                         // dark

        for (String channel : List.of("email", "sms", "push")) {
            System.out.println(NotificationFactory.create(channel).send("Order shipped"));
        }
        // Email: Order shipped / SMS: Order shipped / Push: Order shipped

        UiFactory ui = new DarkFactory();          // switch the whole family by changing one line
        System.out.println(ui.button().render() + " " + ui.checkbox().render());  // [dark button] [dark checkbox]

        Pizza pizza = new Pizza.Builder("Large").cheese().mushrooms().build();
        System.out.println(pizza);                                                // Large pizza +cheese +mushrooms

        Document template = new Document("Offer Letter", new ArrayList<>(List.of("Intro", "Salary")));
        Document copy = template.copy();
        copy.sections.add("Benefits");
        System.out.println(template.sections + " " + copy.sections);              // [Intro, Salary] [Intro, Salary, Benefits]
    }
}
