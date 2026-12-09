/*
 * Recursion Basics
 * Recursion = a method that calls itself on a SMALLER version of the same problem.
 * Every recursive method needs:
 *   1. Base case  -> the smallest input, answered directly (stops the recursion)
 *   2. Recursive case -> solve a smaller input, then use that result
 * Forget the base case -> StackOverflowError.
 */
public class RecursionBasics {

    // Print n down to 1. Work is done BEFORE the call ("head" of the call).
    static void printDescending(int n) {
        if (n == 0) return;                 // base case
        System.out.print(n + " ");
        printDescending(n - 1);
    }

    // Print 1 up to n. Work is done AFTER the call returns (while the stack unwinds).
    static void printAscending(int n) {
        if (n == 0) return;
        printAscending(n - 1);
        System.out.print(n + " ");
    }

    // n! = n * (n-1)!      Time O(n), Space O(n) stack
    static long factorial(int n) {
        if (n <= 1) return 1;               // 0! = 1! = 1
        return n * factorial(n - 1);
    }

    // Sum of digits: 1234 -> 4 + sum(123)
    static int sumOfDigits(int n) {
        if (n == 0) return 0;
        return n % 10 + sumOfDigits(n / 10);
    }

    // Fast power: x^n = (x^(n/2))^2, times x if n is odd.   Time O(log n)
    static long power(long x, int n) {
        if (n == 0) return 1;
        long half = power(x, n / 2);        // compute once, reuse -> log n calls
        if (n % 2 == 0) return half * half;
        return half * half * x;
    }

    // Reverse a string: reverse("abc") = reverse("bc") + 'a'
    static String reverse(String text) {
        if (text.length() <= 1) return text;
        return reverse(text.substring(1)) + text.charAt(0);
    }

    // Palindrome with two indices moving inward
    static boolean isPalindrome(String text, int left, int right) {
        if (left >= right) return true;                       // crossed -> all matched
        if (text.charAt(left) != text.charAt(right)) return false;
        return isPalindrome(text, left + 1, right - 1);
    }

    // Is the array sorted? Check the first pair, then the rest.
    static boolean isSorted(int[] numbers, int index) {
        if (index >= numbers.length - 1) return true;
        return numbers[index] <= numbers[index + 1] && isSorted(numbers, index + 1);
    }

    // GCD (Euclid): gcd(a, b) = gcd(b, a % b)
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        printDescending(5); System.out.println();          // 5 4 3 2 1
        printAscending(5);  System.out.println();          // 1 2 3 4 5
        System.out.println(factorial(5));                  // 120
        System.out.println(sumOfDigits(1234));             // 10
        System.out.println(power(2, 10));                  // 1024
        System.out.println(reverse("hello"));              // olleh
        System.out.println(isPalindrome("racecar", 0, 6)); // true
        System.out.println(isSorted(new int[]{1, 2, 2, 5}, 0)); // true
        System.out.println(gcd(48, 18));                   // 6
    }
}
