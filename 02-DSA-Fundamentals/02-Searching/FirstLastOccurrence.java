/*
 * First / Last Occurrence, Lower Bound / Upper Bound
 * Problem: In a sorted array with DUPLICATES, normal binary search returns ANY matching index.
 *          Often we need the FIRST one, the LAST one, or where a value would be inserted.
 * Idea   : When you find the target, don't stop. Save the answer and keep searching
 *          on the left side (for first) or the right side (for last).
 *
 * lowerBound(x) = first index with value >= x   (insert position for x)
 * upperBound(x) = first index with value >  x
 * count of x    = upperBound(x) - lowerBound(x)
 * Time : O(log n) each   Space: O(1)
 */
public class FirstLastOccurrence {

    static int firstOccurrence(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        int answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) {
                answer = mid;          // possible answer
                right = mid - 1;       // but a smaller index may also match -> go left
            } else if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }

    static int lastOccurrence(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        int answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) {
                answer = mid;          // possible answer
                left = mid + 1;        // a bigger index may also match -> go right
            } else if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }

    // First index whose value is >= target (returns n if every value is smaller).
    static int lowerBound(int[] numbers, int target) {
        int left = 0, right = numbers.length;   // note: right = n (answer may be n)
        while (left < right) {                  // stop when left == right
            int mid = left + (right - left) / 2;
            if (numbers[mid] >= target) {
                right = mid;                    // mid could be the answer, keep it
            } else {
                left = mid + 1;                 // mid is too small
            }
        }
        return left;
    }

    // First index whose value is > target.
    static int upperBound(int[] numbers, int target) {
        int left = 0, right = numbers.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] > target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 2, 3, 5, 5, 8};

        System.out.println(firstOccurrence(numbers, 2));   // 1
        System.out.println(lastOccurrence(numbers, 2));    // 3
        System.out.println(firstOccurrence(numbers, 4));   // -1
        System.out.println(lowerBound(numbers, 5));        // 5
        System.out.println(upperBound(numbers, 5));        // 7
        System.out.println(lowerBound(numbers, 4));        // 5  (4 would be inserted at index 5)
        System.out.println(upperBound(numbers, 2) - lowerBound(numbers, 2)); // 3 (count of 2)
    }
}
