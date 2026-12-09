/*
 * Structural patterns: HOW classes/objects are combined
 *   Adapter, Decorator, Proxy, Facade, Composite
 */
import java.util.*;

public class StructuralPatterns {

    // ---------- 1. Adapter: make an incompatible class fit the interface you need ----------
    interface PaymentGateway { String pay(int amountInRupees); }

    static class LegacyPayPal {                              // third-party API we can't change
        String makePayment(double amountInDollars) { return "PayPal paid $" + amountInDollars; }
    }

    static class PayPalAdapter implements PaymentGateway {   // translates our call into theirs
        private final LegacyPayPal payPal = new LegacyPayPal();
        public String pay(int amountInRupees) {
            return payPal.makePayment(amountInRupees / 80.0);
        }
    }

    // ---------- 2. Decorator: add behaviour by WRAPPING, without changing the class ----------
    interface Coffee { double cost(); String description(); }
    static class SimpleCoffee implements Coffee {
        public double cost() { return 100; }
        public String description() { return "Coffee"; }
    }
    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee inner;
        CoffeeDecorator(Coffee inner) { this.inner = inner; }
    }
    static class Milk extends CoffeeDecorator {
        Milk(Coffee c) { super(c); }
        public double cost() { return inner.cost() + 20; }
        public String description() { return inner.description() + " + milk"; }
    }
    static class Caramel extends CoffeeDecorator {
        Caramel(Coffee c) { super(c); }
        public double cost() { return inner.cost() + 30; }
        public String description() { return inner.description() + " + caramel"; }
    }

    // ---------- 3. Proxy: a stand-in that controls access (lazy loading, caching, security, logging) ----------
    interface ImageService { String load(String name); }
    static class RealImageService implements ImageService {
        int diskReads = 0;
        public String load(String name) { diskReads++; return "image:" + name; }
    }
    static class CachingImageProxy implements ImageService {
        private final RealImageService real;
        private final Map<String, String> cache = new HashMap<>();
        CachingImageProxy(RealImageService real) { this.real = real; }
        public String load(String name) {
            return cache.computeIfAbsent(name, real::load);   // only hits the real service once per name
        }
    }

    // ---------- 4. Facade: one simple method hides a complex subsystem ----------
    static class Inventory { boolean reserve(String item) { return true; } }
    static class Payment { boolean charge(int amount) { return amount > 0; } }
    static class Shipping { String ship(String item) { return "TRACK-" + item.toUpperCase(); } }

    static class OrderFacade {
        private final Inventory inventory = new Inventory();
        private final Payment payment = new Payment();
        private final Shipping shipping = new Shipping();

        String placeOrder(String item, int amount) {          // client calls just this
            if (!inventory.reserve(item)) return "out of stock";
            if (!payment.charge(amount)) return "payment failed";
            return "order placed, tracking id " + shipping.ship(item);
        }
    }

    // ---------- 5. Composite: treat single objects and groups the same way (trees) ----------
    interface FileSystemItem { long size(); }
    record FileItem(String name, long size) implements FileSystemItem { }
    static class Folder implements FileSystemItem {
        private final List<FileSystemItem> children = new ArrayList<>();
        Folder add(FileSystemItem item) { children.add(item); return this; }
        public long size() { return children.stream().mapToLong(FileSystemItem::size).sum(); }   // recursive
    }

    public static void main(String[] args) {
        PaymentGateway gateway = new PayPalAdapter();
        System.out.println(gateway.pay(800));                                    // PayPal paid $10.0

        Coffee order = new Caramel(new Milk(new SimpleCoffee()));               // wrap, wrap
        System.out.println(order.description() + " = " + order.cost());         // Coffee + milk + caramel = 150.0

        RealImageService real = new RealImageService();
        ImageService images = new CachingImageProxy(real);
        images.load("logo"); images.load("logo"); images.load("banner");
        System.out.println("disk reads: " + real.diskReads);                    // disk reads: 2

        System.out.println(new OrderFacade().placeOrder("phone", 15000));       // order placed, tracking id TRACK-PHONE

        Folder root = new Folder()
                .add(new FileItem("a.txt", 100))
                .add(new Folder().add(new FileItem("b.png", 300)).add(new FileItem("c.pdf", 600)));
        System.out.println("total size: " + root.size());                       // total size: 1000
    }
}
