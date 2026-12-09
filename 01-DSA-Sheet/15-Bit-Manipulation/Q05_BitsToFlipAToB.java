/*
 * Q5. Count Number of Bits to be Flipped to Convert A to B
 * Companies: MAQ Software
 *
 * Problem : How many bits differ between A and B?
 * Example : A = 10 (1010), B = 20 (10100)  ->  4
 *
 * Approach: A ^ B has 1s exactly where they differ. Count its set bits.
 * Time: O(number of set bits)   Space: O(1)
 */
public class Q05_BitsToFlipAToB {

    static int countBitsFlip(int a, int b) {
        int diff = a ^ b, count = 0;
        while (diff != 0) {
            diff &= diff - 1;   // remove one differing bit
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countBitsFlip(10, 20)); // 4
        System.out.println(countBitsFlip(20, 25)); // 3
    }
}
