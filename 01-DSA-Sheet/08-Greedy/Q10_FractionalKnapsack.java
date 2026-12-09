import java.util.Arrays;

/*
 * Q10. Fractional Knapsack Problem
 * Companies: Microsoft
 *
 * Problem : Items have value and weight. Fill a bag of capacity W to maximize value.
 *           You may take a FRACTION of an item.
 * Example : values = [60, 100, 120], weights = [10, 20, 30], W = 50  ->  240.0
 *
 * Approach: Greedy by value per unit weight. Sort items by value/weight (high first),
 *           take whole items while they fit, then a fraction of the next one.
 * Time: O(n log n)   Space: O(n)
 */
public class Q10_FractionalKnapsack {

    static double maxValue(int[] values, int[] weights, int capacity) {
        int n = values.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Double.compare(
                (double) values[b] / weights[b], (double) values[a] / weights[a]));  // best ratio first

        double total = 0;
        for (int i : order) {
            if (capacity >= weights[i]) {             // take the whole item
                capacity -= weights[i];
                total += values[i];
            } else {                                  // take only the fraction that fits
                total += (double) values[i] * capacity / weights[i];
                break;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(maxValue(new int[]{60, 100, 120}, new int[]{10, 20, 30}, 50)); // 240.0
    }
}
