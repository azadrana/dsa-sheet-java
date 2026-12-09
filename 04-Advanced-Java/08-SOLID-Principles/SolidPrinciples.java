/*
 * SOLID principles, each with a "bad" idea described in comments and a "good" design in code.
 *  S - Single Responsibility   : one class, one reason to change
 *  O - Open/Closed             : open for extension, closed for modification
 *  L - Liskov Substitution     : a subclass must work wherever its parent is expected
 *  I - Interface Segregation   : many small interfaces > one fat interface
 *  D - Dependency Inversion    : depend on abstractions, not concrete classes
 */
import java.util.*;

public class SolidPrinciples {

    // ---------- S: Single Responsibility ----------
    // BAD: class Invoice { calculateTotal(); printInvoice(); saveToDatabase(); sendEmail(); }
    //      -> changes to printing, DB or email all touch the same class.
    record Invoice(String customer, List<Double> items) {
        double total() { return items.stream().mapToDouble(Double::doubleValue).sum(); }   // only business data
    }
    static class InvoicePrinter { String print(Invoice i) { return i.customer() + " owes " + i.total(); } }
    static class InvoiceRepository { List<Invoice> saved = new ArrayList<>(); void save(Invoice i) { saved.add(i); } }

    // ---------- O: Open/Closed ----------
    // BAD: double area(Object s) { if (s instanceof Circle) ... else if (s instanceof Square) ... }
    //      -> every new shape means editing this method.
    interface Shape { double area(); }
    record Circle(double r) implements Shape { public double area() { return Math.PI * r * r; } }
    record Square(double side) implements Shape { public double area() { return side * side; } }
    record Triangle(double base, double height) implements Shape {    // NEW shape: no existing code changed
        public double area() { return 0.5 * base * height; }
    }
    static double totalArea(List<Shape> shapes) {
        return shapes.stream().mapToDouble(Shape::area).sum();
    }

    // ---------- L: Liskov Substitution ----------
    // BAD: class Bird { void fly(); }  class Penguin extends Bird { void fly() { throw new UnsupportedOperationException(); } }
    //      -> code that calls bird.fly() breaks when given a Penguin.
    interface Bird { String eat(); }
    interface FlyingBird extends Bird { String fly(); }
    static class Sparrow implements FlyingBird {
        public String eat() { return "sparrow eats seeds"; }
        public String fly() { return "sparrow flies"; }
    }
    static class Penguin implements Bird {
        public String eat() { return "penguin eats fish"; }       // no fly() promised, nothing to break
    }

    // ---------- I: Interface Segregation ----------
    // BAD: interface Worker { work(); eat(); sleep(); }  -> a Robot must implement eat() and sleep()
    interface Workable { String work(); }
    interface Eatable { String eat(); }
    static class Human implements Workable, Eatable {
        public String work() { return "human works"; }
        public String eat() { return "human eats"; }
    }
    static class Robot implements Workable {                      // only what it needs
        public String work() { return "robot works"; }
    }

    // ---------- D: Dependency Inversion ----------
    // BAD: class OrderService { private MySqlDatabase db = new MySqlDatabase(); }  -> stuck with MySQL, hard to test
    interface OrderRepository { void save(String order); List<String> findAll(); }
    static class InMemoryOrderRepository implements OrderRepository {
        private final List<String> orders = new ArrayList<>();
        public void save(String order) { orders.add(order); }
        public List<String> findAll() { return orders; }
    }
    static class OrderService {
        private final OrderRepository repository;                 // depends on the INTERFACE
        OrderService(OrderRepository repository) {                // injected from outside (Spring does this)
            this.repository = repository;
        }
        void placeOrder(String order) { repository.save(order); }
    }

    public static void main(String[] args) {
        Invoice invoice = new Invoice("Asha", List.of(100.0, 250.0));
        InvoiceRepository repo = new InvoiceRepository();
        repo.save(invoice);
        System.out.println("S: " + new InvoicePrinter().print(invoice) + ", saved " + repo.saved.size()); // S: Asha owes 350.0, saved 1

        System.out.printf("O: total area %.2f%n", totalArea(List.of(new Square(2), new Triangle(4, 3)))); // O: total area 10.00

        List<Bird> birds = List.of(new Sparrow(), new Penguin());
        birds.forEach(b -> System.out.println("L: " + b.eat()));    // every Bird can safely eat()
        System.out.println("L: " + new Sparrow().fly());

        List<Workable> workers = List.of(new Human(), new Robot());
        workers.forEach(w -> System.out.println("I: " + w.work()));

        OrderService service = new OrderService(new InMemoryOrderRepository());  // swap for a MySQL repo later
        service.placeOrder("order-1");
        System.out.println("D: order placed through an abstraction");
    }
}
