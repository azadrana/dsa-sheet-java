/*
 * Exception Handling: try / catch / finally, checked vs unchecked, throw vs throws,
 * try-with-resources, custom exceptions, exception chaining
 */
import java.io.*;
import java.util.*;

public class ExceptionsDemo {

    // ---------- Custom exceptions ----------
    // Checked (extends Exception): caller MUST handle or declare it
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) { super(message); }
    }

    // Unchecked (extends RuntimeException): programming / validation errors
    static class InvalidAmountException extends RuntimeException {
        InvalidAmountException(String message) { super(message); }
    }

    static double balance = 1000;

    // `throws` declares that this method may throw a checked exception
    static void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be positive: " + amount); // `throw` creates it
        if (amount > balance) throw new InsufficientBalanceException("Need " + amount + ", have " + balance);
        balance -= amount;
    }

    // ---------- A resource that prints when it is closed ----------
    static class DemoResource implements AutoCloseable {
        private final String name;
        DemoResource(String name) { this.name = name; System.out.println("open " + name); }
        void use() { System.out.println("use " + name); }
        @Override public void close() { System.out.println("close " + name); }
    }

    // finally runs even when the try block returns
    static int finallyDemo() {
        try {
            return 1;
        } finally {
            System.out.println("finally runs before the method returns");
        }
    }

    public static void main(String[] args) {
        // 1. Basic try / catch / finally
        try {
            int[] numbers = new int[3];
            numbers[5] = 10;                                        // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());        // Caught: Index 5 out of bounds for length 3
        } finally {
            System.out.println("finally always runs");
        }

        // 2. Multiple catches: most specific FIRST; multi-catch with |
        String[] inputs = {"42", "abc", null};
        for (String input : inputs) {
            try {
                System.out.println("parsed " + Integer.parseInt(input.trim()));
            } catch (NumberFormatException | NullPointerException e) {
                System.out.println("bad input: " + e.getClass().getSimpleName());
            }
        }
        // parsed 42 / bad input: NumberFormatException / bad input: NullPointerException

        // 3. Custom checked and unchecked exceptions
        try {
            withdraw(300);
            withdraw(5000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checked: " + e.getMessage());       // Checked: Need 5000.0, have 700.0
        }
        try {
            withdraw(-5);
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println("Unchecked: " + e.getMessage());     // Unchecked: Amount must be positive: -5.0
        }

        // 4. try-with-resources: close() is called automatically, in REVERSE order
        try (DemoResource db = new DemoResource("db"); DemoResource file = new DemoResource("file")) {
            db.use();
            file.use();
        }
        // open db / open file / use db / use file / close file / close db

        // 5. finally vs return
        System.out.println("returned " + finallyDemo());

        // 6. Exception chaining: wrap a low-level exception, keep the original as the cause
        try {
            try {
                new FileReader("missing-file.txt");
            } catch (FileNotFoundException e) {
                throw new IllegalStateException("Could not load config", e);
            }
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage() + " <- caused by " + e.getCause().getClass().getSimpleName());
            // Could not load config <- caused by FileNotFoundException
        }

        // 7. Common runtime exceptions
        List<Runnable> mistakes = List.of(
                () -> { String s = null; s.length(); },                          // NullPointerException
                () -> { Object o = "x"; Integer i = (Integer) o; },              // ClassCastException
                () -> System.out.println(10 / 0),                                // ArithmeticException
                () -> List.of(1).add(2),                                         // UnsupportedOperationException
                () -> { List<Integer> l = new ArrayList<>(List.of(1, 2, 3));
                        for (Integer x : l) l.remove(x); });                     // ConcurrentModificationException
        for (Runnable mistake : mistakes) {
            try {
                mistake.run();
            } catch (RuntimeException e) {
                System.out.println("  " + e.getClass().getSimpleName());
            }
        }
    }
}
