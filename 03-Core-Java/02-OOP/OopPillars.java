/*
 * The 4 Pillars of OOP
 *  1. Encapsulation : hide data (private fields), expose safe methods (getters/setters with checks)
 *  2. Inheritance   : a child class reuses and extends a parent ("is-a": Dog is an Animal)
 *  3. Polymorphism  : one name, many forms
 *        - compile time: method OVERLOADING (same name, different parameters)
 *        - run time    : method OVERRIDING (child redefines a parent method; the actual object
 *                        type decides which one runs = dynamic dispatch)
 *  4. Abstraction   : show WHAT an object does, hide HOW (abstract classes, interfaces)
 */
import java.util.*;

public class OopPillars {

    // ---------- 1. Encapsulation ----------
    static class BankAccount {
        private double balance;                 // nobody outside can set this directly

        public double getBalance() { return balance; }

        public void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
            balance += amount;
        }

        public boolean withdraw(double amount) {
            if (amount > balance) return false; // rule enforced in ONE place
            balance -= amount;
            return true;
        }
    }

    // ---------- 4. Abstraction (abstract class) + 2. Inheritance ----------
    static abstract class Shape {
        private final String name;
        Shape(String name) { this.name = name; }

        abstract double area();                 // WHAT: every shape has an area. HOW: decided by children

        String describe() {                     // concrete method shared by all children
            return name + " with area " + String.format("%.2f", area());
        }
    }

    static class Circle extends Shape {
        private final double radius;
        Circle(double radius) {
            super("Circle");                    // call the parent constructor first
            this.radius = radius;
        }
        @Override
        double area() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        private final double width, height;
        Rectangle(double width, double height) {
            super("Rectangle");
            this.width = width;
            this.height = height;
        }
        @Override
        double area() { return width * height; }
    }

    // ---------- 3. Polymorphism ----------
    static class Animal {
        String sound() { return "..."; }
    }
    static class Dog extends Animal {
        @Override String sound() { return "Woof"; }   // runtime polymorphism (overriding)
        String fetch() { return "fetching"; }
    }
    static class Cat extends Animal {
        @Override String sound() { return "Meow"; }
    }

    static class Calculator {                           // compile-time polymorphism (overloading)
        int add(int a, int b) { return a + b; }
        int add(int a, int b, int c) { return a + b + c; }
        double add(double a, double b) { return a + b; }
    }

    public static void main(String[] args) {
        // Encapsulation
        BankAccount account = new BankAccount();
        account.deposit(500);
        System.out.println(account.withdraw(800) + " " + account.getBalance());  // false 500.0

        // Abstraction + inheritance: work with the parent type, children supply the details
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3));
        for (Shape shape : shapes) System.out.println(shape.describe());
        // Circle with area 3.14
        // Rectangle with area 6.00

        // Runtime polymorphism: reference type Animal, object type decides the method
        Animal[] animals = {new Dog(), new Cat(), new Animal()};
        for (Animal animal : animals) System.out.print(animal.sound() + " ");
        System.out.println();                                                // Woof Meow ...

        Animal pet = new Dog();                 // upcasting (automatic)
        // pet.fetch();                         // compile error: Animal has no fetch()
        if (pet instanceof Dog dog) {           // downcasting safely with pattern matching
            System.out.println(dog.fetch());                                 // fetching
        }

        // Compile-time polymorphism
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3) + " " + calc.add(2, 3, 4) + " " + calc.add(1.5, 2.5)); // 5 9 4.0
    }
}
