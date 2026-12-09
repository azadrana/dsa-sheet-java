/*
 * Ternary Search (find the peak of a UNIMODAL function/array)
 * Unimodal = strictly increases, then strictly decreases (one peak), like a mountain.
 * Idea : Pick two points m1 < m2.
 *          f(m1) < f(m2) -> the peak is to the right of m1 -> left = m1 + 1
 *          otherwise     -> the peak is to the left of m2  -> right = m2 - 1
 * Time : O(log n)   Space: O(1)
 * Note : For arrays, binary search on "arr[mid] < arr[mid+1]" is simpler
 *        (LeetCode 852). Ternary search is mostly used on continuous functions.
 */
public class TernarySearch {

    // Index of the maximum element in a strictly increasing-then-decreasing array.
    static int peakIndex(int[] numbers) {
        int left = 0, right = numbers.length - 1;
        while (right - left > 2) {                      // shrink until 3 or fewer elements
            int m1 = left + (right - left) / 3;
            int m2 = right - (right - left) / 3;
            if (numbers[m1] < numbers[m2]) {
                left = m1 + 1;                          // peak is not in [left, m1]
            } else {
                right = m2 - 1;                         // peak is not in [m2, right]
            }
        }
        // check the few remaining candidates
        int best = left;
        for (int i = left; i <= right; i++) {
            if (numbers[i] > numbers[best]) best = i;
        }
        return best;
    }

    // Continuous version: maximum of f(x) = -(x-3)^2 + 5 on [0, 10]  -> x = 3
    static double maximumOfFunction() {
        double left = 0, right = 10;
        for (int iteration = 0; iteration < 100; iteration++) {   // 100 rounds -> very precise
            double m1 = left + (right - left) / 3;
            double m2 = right - (right - left) / 3;
            if (f(m1) < f(m2)) left = m1;
            else right = m2;
        }
        return (left + right) / 2;
    }

    static double f(double x) {
        return -(x - 3) * (x - 3) + 5;
    }

    public static void main(String[] args) {
        System.out.println(peakIndex(new int[]{1, 3, 8, 12, 4, 2}));       // 3
        System.out.println(peakIndex(new int[]{1, 2, 3, 4, 5, 6, 0}));     // 5
        System.out.printf("%.4f%n", maximumOfFunction());                   // 3.0000
    }
}
