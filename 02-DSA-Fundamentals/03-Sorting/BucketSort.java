/*
 * Bucket Sort
 * Idea : Spread values into buckets by range (e.g. 0.0-0.1, 0.1-0.2, ...),
 *        sort each small bucket, then join the buckets in order.
 * Time : O(n + k) average when values are UNIFORMLY spread, O(n^2) worst (all in one bucket)
 * Space: O(n + k)   Stable: Yes if each bucket uses a stable sort
 * Use  : floating point numbers uniformly distributed in [0, 1).
 */
import java.util.*;

public class BucketSort {

    static void bucketSort(double[] numbers) {
        int n = numbers.length;
        List<List<Double>> buckets = new ArrayList<>();
        for (int i = 0; i < n; i++) buckets.add(new ArrayList<>());   // n empty buckets

        for (double value : numbers) {
            int bucketIndex = (int) (value * n);      // value in [0,1) -> bucket 0..n-1
            buckets.get(bucketIndex).add(value);
        }

        int index = 0;
        for (List<Double> bucket : buckets) {
            Collections.sort(bucket);                 // each bucket is small
            for (double value : bucket) numbers[index++] = value;
        }
    }

    public static void main(String[] args) {
        double[] numbers = {0.42, 0.32, 0.23, 0.52, 0.25, 0.47, 0.51};
        bucketSort(numbers);
        System.out.println(Arrays.toString(numbers));
        // [0.23, 0.25, 0.32, 0.42, 0.47, 0.51, 0.52]
    }
}
