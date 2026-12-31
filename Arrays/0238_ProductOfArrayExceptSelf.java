import java.util.Arrays;

// LeetCode 238: Product of Array Except Self
// Day 23

public class ProductOfArrayExceptSelf_Day23_238 {

    // Approach 1: Brute Force
    // For every index, multiply all elements except itself
    // Time Complexity: O(n^2)
    // Space Complexity: O(n) - for result array
    public static int[] product(int[] nums) {
        int[] newNums = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int mul = 1;

            // Product of left side
            for (int j = 0; j < i; j++) {
                mul *= nums[j];
            }

            // Product of right side
            for (int j = i + 1; j < nums.length; j++) {
                mul *= nums[j];
            }

            newNums[i] = mul;
        }
        return newNums;
    }

    // Approach 2: Optimal (Prefix + Suffix Product)
    // First pass: store product of left elements
    // Second pass: multiply with product of right elements
    // Time Complexity: O(n)
    // Space Complexity: O(1) - excluding result array
    public static int[] productOf(int[] nums) {
        int[] result = new int[nums.length];

        int leftPro = 1;
        for (int i = 0; i < nums.length; i++) {
            result[i] = leftPro;
            leftPro *= nums[i];
        }

        int rightPro = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] = result[i] * rightPro;
            rightPro *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};

        System.out.println("Brute Force: " + Arrays.toString(product(nums)));
        System.out.println("Optimal: " + Arrays.toString(productOf(nums)));
        // Output: [24, 12, 8, 6]
    }
}
