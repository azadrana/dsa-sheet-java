/*
 * Java Basics Demo: data types, casting, operators, control flow, arrays
 * Run: java 03-Core-Java/01-Java-Basics/JavaBasicsDemo.java
 */
import java.util.Arrays;

public class JavaBasicsDemo {

    public static void main(String[] args) {
        // ---------- 1. Primitive data types (8 of them) ----------
        byte smallNumber = 127;            // 1 byte : -128 to 127
        short shortNumber = 32_000;        // 2 bytes
        int count = 2_000_000_000;         // 4 bytes: about ±2.1 billion (default for whole numbers)
        long population = 8_000_000_000L;  // 8 bytes: needs the L suffix
        float price = 99.5f;               // 4 bytes: needs the f suffix
        double pi = 3.14159;               // 8 bytes (default for decimals)
        char grade = 'A';                  // 2 bytes: one UTF-16 character
        boolean isJavaFun = true;          // true / false
        System.out.println(smallNumber + " " + shortNumber + " " + count + " " + population
                + " " + price + " " + pi + " " + grade + " " + isJavaFun);
        // 127 32000 2000000000 8000000000 99.5 3.14159 A true

        // ---------- 2. Type casting ----------
        int whole = 10;
        double widened = whole;            // implicit (widening): int -> double, safe
        double decimal = 9.99;
        int narrowed = (int) decimal;      // explicit (narrowing): decimal part is CUT, not rounded
        System.out.println(widened + " " + narrowed);          // 10.0 9

        int big = 130;
        byte overflowed = (byte) big;      // 130 doesn't fit in a byte -> wraps around
        System.out.println(overflowed);                        // -126

        // Integer overflow happens silently!
        int max = Integer.MAX_VALUE;
        System.out.println(max + 1);                           // -2147483648
        System.out.println((long) max + 1);                    // 2147483648 (cast first, then add)

        // ---------- 3. Operators ----------
        System.out.println(7 / 2 + " " + 7 % 2 + " " + 7.0 / 2);  // 3 1 3.5 (int division drops the decimal)
        int x = 5;
        int a = x++;                       // post-increment: use 5, then x becomes 6
        int b = ++x;                       // pre-increment : x becomes 7, then use 7
        System.out.println(a + " " + b + " " + x);              // 5 7 7

        // && and || are short-circuit: the right side runs only if needed
        String name = null;
        if (name != null && name.length() > 3) {               // no NullPointerException
            System.out.println("long name");
        }
        int marks = 72;
        String result = marks >= 40 ? "pass" : "fail";         // ternary operator
        System.out.println(result);                            // pass

        // ---------- 4. Control flow ----------
        for (int i = 1; i <= 5; i++) {
            if (i == 2) continue;          // skip this iteration
            if (i == 5) break;             // leave the loop
            System.out.print(i + " ");
        }
        System.out.println();                                   // 1 3 4

        int day = 3;
        String dayName = switch (day) {    // switch expression (Java 14+), no fall-through
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> "Invalid";
        };
        System.out.println(dayName);                            // Weekday

        int n = 0;
        do {                               // do-while runs at least once
            n++;
        } while (n < 0);
        System.out.println(n);                                  // 1

        // ---------- 5. Arrays ----------
        int[] numbers = {5, 3, 8};
        int[] copy = numbers;              // copies the REFERENCE, both point to the same array
        copy[0] = 100;
        System.out.println(numbers[0]);                         // 100
        int[] realCopy = Arrays.copyOf(numbers, numbers.length);
        realCopy[0] = 1;
        System.out.println(numbers[0] + " " + realCopy[0]);     // 100 1

        int[][] matrix = new int[2][3];    // 2 rows, 3 columns, filled with 0
        matrix[1][2] = 9;
        System.out.println(Arrays.deepToString(matrix));        // [[0, 0, 0], [0, 0, 9]]

        String[] words = new String[2];    // default values: 0, false, null
        System.out.println(words[0]);                           // null

        // Enhanced for loop (read-only view of each element)
        int sum = 0;
        for (int value : new int[]{1, 2, 3}) sum += value;
        System.out.println(sum);                                // 6

        // var (Java 10+): the compiler infers the type, still statically typed
        var message = "hello";             // message is a String
        System.out.println(message.toUpperCase());              // HELLO
    }
}
