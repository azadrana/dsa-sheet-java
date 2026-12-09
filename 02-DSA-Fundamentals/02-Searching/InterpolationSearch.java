/*
 * Interpolation Search (sorted, UNIFORMLY distributed values)
 * Idea : Binary search always checks the middle. Interpolation search guesses the position
 *        the way you open a dictionary: a word starting with 'b' is near the front.
 *            pos = low + (target - arr[low]) * (high - low) / (arr[high] - arr[low])
 * Time : O(log log n) average for uniform data, O(n) worst case (skewed data)
 * Space: O(1)
 */
public class InterpolationSearch {

    static int interpolationSearch(int[] numbers, int target) {
        int low = 0, high = numbers.length - 1;

        // target must lie between numbers[low] and numbers[high]
        while (low <= high && target >= numbers[low] && target <= numbers[high]) {
            if (numbers[low] == numbers[high]) {          // all values equal, avoid divide by 0
                return numbers[low] == target ? low : -1;
            }
            // estimate the position proportionally
            int position = low + (int) ((long) (target - numbers[low]) * (high - low)
                                        / (numbers[high] - numbers[low]));

            if (numbers[position] == target) return position;
            if (numbers[position] < target) low = position + 1;
            else high = position - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        System.out.println(interpolationSearch(numbers, 70));   // 6 (found in the first guess)
        System.out.println(interpolationSearch(numbers, 10));   // 0
        System.out.println(interpolationSearch(numbers, 65));   // -1
    }
}
