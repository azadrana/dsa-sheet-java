/*
 * Interface vs Abstract Class + Composition over Inheritance
 *
 * Interface = a CONTRACT ("can do"): Flyable, Comparable, Runnable.
 *   - methods are public abstract by default; can have default, static and private methods (Java 8/9+)
 *   - fields are public static final (constants)
 *   - a class can implement MANY interfaces (Java's answer to multiple inheritance)
 * Abstract class = a PARTIAL base class ("is-a"): shared state + some implemented methods.
 *   - can have constructors, instance fields, any access modifiers
 *   - a class can extend only ONE class
 */
public class InterfacesAndAbstractClasses {

    interface Payment {
        double FEE_PERCENT = 2.0;                 // public static final constant

        boolean pay(double amount);              // abstract

        default String receipt(double amount) {  // default method: shared implementation
            return "Paid " + amount + " (+" + fee(amount) + " fee) via " + getClass().getSimpleName();
        }

        static double fee(double amount) {       // static helper on the interface
            return amount * FEE_PERCENT / 100;
        }
    }

    interface Refundable {
        boolean refund(double amount);
    }

    // One class, two interfaces
    static class UpiPayment implements Payment, Refundable {
        public boolean pay(double amount) { return amount <= 100_000; }   // UPI limit
        public boolean refund(double amount) { return true; }
    }

    static class CardPayment implements Payment {
        public boolean pay(double amount) { return true; }
    }

    // Abstract class with state + constructor + template method
    static abstract class Employee {
        protected final String name;
        protected final double baseSalary;

        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        abstract double bonus();                 // each type decides

        final double totalPay() {                // final: children cannot change the formula
            return baseSalary + bonus();
        }
    }

    static class Manager extends Employee {
        Manager(String name, double salary) { super(name, salary); }
        double bonus() { return baseSalary * 0.20; }
    }

    static class Developer extends Employee {
        Developer(String name, double salary) { super(name, salary); }
        double bonus() { return baseSalary * 0.10; }
    }

    // Composition ("has-a"): Car HAS an Engine. Swap engines without changing Car.
    interface Engine { String start(); }
    static class PetrolEngine implements Engine { public String start() { return "Vroom (petrol)"; } }
    static class ElectricEngine implements Engine { public String start() { return "Hmmm (electric)"; } }

    static class Car {
        private final Engine engine;             // depends on the interface, not a concrete class
        Car(Engine engine) { this.engine = engine; }
        String drive() { return engine.start(); }
    }

    public static void main(String[] args) {
        Payment upi = new UpiPayment();
        System.out.println(upi.pay(500) + " | " + upi.receipt(500));  // true | Paid 500.0 (+10.0 fee) via UpiPayment
        System.out.println(new CardPayment().receipt(1000));          // Paid 1000.0 (+20.0 fee) via CardPayment
        System.out.println(upi instanceof Refundable);                // true

        Employee[] team = {new Manager("Asha", 100_000), new Developer("Ravi", 80_000)};
        for (Employee e : team) System.out.println(e.name + " " + e.totalPay());
        // Asha 120000.0
        // Ravi 88000.0

        System.out.println(new Car(new PetrolEngine()).drive());      // Vroom (petrol)
        System.out.println(new Car(new ElectricEngine()).drive());    // Hmmm (electric)
    }
}
