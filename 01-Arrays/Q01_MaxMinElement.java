/*
 * Q1. Maximum and Minimum Element in an Array
 * Companies: ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe
 *
 * Problem : Find the largest and the smallest number in an array.
 * Example : [3, 5, 1, 8, 2]  ->  Max = 8, Min = 1
 *
 * Approach: Start with the first element as both max and min.
 *           Visit every element once and update max/min when needed.
 * Time: O(n)   Space: O(1)
 */
public class Q01_MaxMinElement {

    static int[] findMaxMin(int[] arr) {
        int max = arr[0];                 // assume first element is the maximum
        int min = arr[0];                 // assume first element is the minimum

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];   // found a bigger number
            if (arr[i] < min) min = arr[i];   // found a smaller number
        }
        return new int[]{max, min};       // return both values together
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 8, 2};
        int[] result = findMaxMin(arr);
        System.out.println("Max = " + result[0] + ", Min = " + result[1]); // Max = 8, Min = 1
    }
}
