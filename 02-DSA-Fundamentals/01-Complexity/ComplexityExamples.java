/*
 * Complexity Examples
 * One method per complexity class. Each method counts how many "steps" it performs,
 * so you can SEE how the work grows when n doubles.
 */
public class ComplexityExamples {

    // O(1): the work does not depend on n at all.
    static long constant(int[] numbers) {
        long steps = 0;
        int first = numbers[0];   // one array access
        steps++;
        return steps;
    }

    // O(log n): n is halved every iteration (like binary search).
    static long logarithmic(int n) {
        long steps = 0;
        for (int i = n; i > 1; i = i / 2) {   // n, n/2, n/4, ... 1
            steps++;
        }
        return steps;
    }

    // O(n): one loop over the input.
    static long linear(int n) {
        long steps = 0;
        for (int i = 0; i < n; i++) {
            steps++;
        }
        return steps;
    }

    // O(n log n): a loop of n, and inside it a loop that halves (like merge sort).
    static long linearithmic(int n) {
        long steps = 0;
        for (int i = 0; i < n; i++) {            // n times
            for (int j = n; j > 1; j = j / 2) {  // log n times
                steps++;
            }
        }
        return steps;
    }

    // O(n^2): loop inside loop, both over n.
    static long quadratic(int n) {
        long steps = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                steps++;
            }
        }
        return steps;
    }

    // Still O(n^2): the inner loop runs i times, total = n(n-1)/2.
    static long triangle(int n) {
        long steps = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                steps++;
            }
        }
        return steps;
    }

    // O(2^n): each call makes two more calls (naive Fibonacci).
    static long callCount = 0;
    static long fibonacci(int n) {
        callCount++;                  // count every call
        if (n <= 1) return n;         // base case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("O(1)       : " + constant(new int[]{5, 6, 7}) + " step");

        // Double n each time and watch how the step count changes.
        System.out.println("\n    n | log n |      n | n log n |       n^2 | n(n-1)/2");
        for (int n = 1000; n <= 8000; n *= 2) {
            System.out.printf("%5d | %5d | %6d | %7d | %9d | %8d%n",
                    n, logarithmic(n), linear(n), linearithmic(n), quadratic(n), triangle(n));
        }
        // When n doubles: log n grows by 1, n doubles, n^2 becomes 4 times bigger.

        System.out.println("\nO(2^n) naive Fibonacci:");
        for (int n = 10; n <= 25; n += 5) {
            callCount = 0;
            fibonacci(n);
            System.out.println("  fib(" + n + ") made " + callCount + " calls");
        }
        // Expected: 177, 1973, 21891, 242785 calls -> about 11x more every +5
    }
}
