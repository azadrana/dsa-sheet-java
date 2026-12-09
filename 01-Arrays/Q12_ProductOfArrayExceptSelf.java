import java.util.Arrays;

/*
 * Q12. Product of Array Except Self  (LeetCode 238)
 * Companies: Microsoft, Facebook
 *
 * Problem : answer[i] = product of all elements except nums[i]. No division allowed.
 * Example : [1, 2, 3, 4]  ->  [24, 12, 8, 6]
 *
 * Approach: answer[i] = (product of everything on the left) * (product of everything on the right).
 *           First pass stores left products in answer, second pass multiplies right products.
 * Time: O(n)   Space: O(1) extra (output array not counted)
 */
public class Q12_ProductOfArrayExceptSelf {

    static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        answer[0] = 1;                                   // nothing on the left of index 0
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];     // product of all elements on the left
        }

        int rightProduct = 1;                            // product of elements on the right
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = answer[i] * rightProduct;        // left product * right product
            rightProduct *= nums[i];                     // include current for the next index
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4}))); // [24, 12, 8, 6]
    }
}
