/**
 * LeetCode 53. Maximum Subarray
 * 
 * Problem: Given an integer array nums, find the subarray
 * with the largest sum, and return its sum.
 */
public class MaximumSubarray_Day22_53 {

    /**
     * Approach 1: Brute Force
     * For every starting index i, keep adding elements
     * and track the maximum sum.
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public static int maxSubBrute(int[] nums) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currSum = 0;
            for (int j = i; j < nums.length; j++) {
                currSum += nums[j];
                maxSum = Math.max(currSum, maxSum);
            }
        }
        return maxSum;
    }

    /**
     * Approach 2: Optimal (Kadane's Algorithm)
     * Keep adding elements to currSum. If currSum becomes
     * negative, reset it to 0 as it will only decrease future sum.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int maxSubOptimal(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            maxSum = Math.max(maxSum, currSum);

            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(maxSubOptimal(nums)); // Output: 6
    }
}
