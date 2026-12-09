/*
 * Lambdas, functional interfaces, method references, Optional (Java 8)
 */
import java.util.*;
import java.util.function.*;

public class LambdasDemo {

    // A functional interface = exactly ONE abstract method -> can be written as a lambda
    @FunctionalInterface
    interface Discount {
        double apply(double price);
    }

    static String findEmailByUser(String user) {
        Map<String, String> emails = Map.of("asha", "asha@mail.com");
        return emails.get(user);                  // may return null
    }

    static Optional<String> findEmail(String user) {
        return Optional.ofNullable(findEmailByUser(user));   // make "maybe missing" explicit
    }

    public static void main(String[] args) {
        // ---------- 1. Lambda syntax ----------
        Discount festive = price -> price * 0.9;                 // one param, expression body
        Discount flat = (double price) -> {                      // block body with return
            double result = price - 100;
            return Math.max(result, 0);
        };
        System.out.println(festive.apply(1000) + " " + flat.apply(1000));   // 900.0 900.0

        // Old way (anonymous class) vs lambda
        Comparator<String> byLengthOld = new Comparator<>() {
            @Override public int compare(String a, String b) { return Integer.compare(a.length(), b.length()); }
        };
        Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
        List<String> words = new ArrayList<>(List.of("banana", "fig", "apple"));
        words.sort(byLength);
        System.out.println(words + " " + (byLengthOld.compare("a", "bb") < 0));   // [fig, apple, banana] true

        // ---------- 2. Built-in functional interfaces (java.util.function) ----------
        Predicate<Integer> isEven = n -> n % 2 == 0;             // T -> boolean
        Function<String, Integer> length = String::length;       // T -> R
        Consumer<String> printer = s -> System.out.print(s + " ");   // T -> void
        Supplier<List<String>> listMaker = ArrayList::new;       // () -> T
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;  // (T, U) -> R
        UnaryOperator<String> shout = s -> s.toUpperCase() + "!";     // T -> T
        BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder()); // (T, T) -> T

        System.out.println(isEven.test(4) + " " + length.apply("hello") + " " + add.apply(2, 3)
                + " " + shout.apply("hi") + " " + max.apply(3, 9));   // true 5 5 HI! 9
        printer.accept("consumed");
        System.out.println(listMaker.get().isEmpty());                // consumed true

        // Composing them
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> positiveEven = isPositive.and(isEven);
        System.out.println(positiveEven.test(4) + " " + positiveEven.test(-4) + " " + isEven.negate().test(3)); // true false true
        Function<Integer, Integer> doubleIt = n -> n * 2;
        Function<Integer, Integer> plusOne = n -> n + 1;
        System.out.println(doubleIt.andThen(plusOne).apply(5) + " " + doubleIt.compose(plusOne).apply(5)); // 11 12

        // Primitive specializations avoid boxing: IntPredicate, IntFunction, ToIntFunction, IntBinaryOperator...
        java.util.function.IntBinaryOperator multiply = (a, b) -> a * b;
        System.out.println(multiply.applyAsInt(6, 7));                // 42

        // ---------- 3. Method references (shorter lambdas) ----------
        List<String> names = List.of("ravi", "asha", "neha");
        names.forEach(System.out::println);         // instance method of a particular object
        Function<String, Integer> parse = Integer::parseInt;          // static method
        Function<String, String> upper = String::toUpperCase;         // instance method of an arbitrary object
        Supplier<StringBuilder> newBuilder = StringBuilder::new;      // constructor
        System.out.println(parse.apply("12") + 1 + " " + upper.apply("x") + " " + newBuilder.get().append("ok"));  // 13 X ok

        // ---------- 4. Effectively final capture ----------
        int bonus = 500;                           // can't be changed later if a lambda uses it
        Function<Integer, Integer> addBonus = salary -> salary + bonus;
        // bonus = 600;                            // compile error
        System.out.println(addBonus.apply(1000));                     // 1500

        // ---------- 5. Optional: no more null checks everywhere ----------
        System.out.println(findEmail("asha").orElse("no email"));     // asha@mail.com
        System.out.println(findEmail("ravi").orElse("no email"));     // no email
        System.out.println(findEmail("asha").map(String::toUpperCase).orElse("-"));   // ASHA@MAIL.COM
        findEmail("asha").ifPresent(email -> System.out.println("send to " + email)); // send to asha@mail.com
        System.out.println(findEmail("ravi").isPresent() + " " + findEmail("ravi").isEmpty());   // false true
        String domain = findEmail("asha").filter(e -> e.endsWith(".com")).map(e -> e.substring(e.indexOf('@') + 1)).orElseThrow();
        System.out.println(domain);                                   // mail.com
        try {
            findEmail("ravi").orElseThrow(() -> new NoSuchElementException("user has no email"));
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());                       // user has no email
        }
        // orElse(x) ALWAYS evaluates x; orElseGet(() -> x) only when empty -> use orElseGet for expensive defaults
    }
}
