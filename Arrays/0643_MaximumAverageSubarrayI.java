/**
 * LeetCode 643. Maximum Average Subarray I
 * 
 * Problem: Find a contiguous subarray of length k
 * that has the maximum average value and return this value.
 */
public class MaximumAverageSubarrayI_Day20_643 {

    /**
     * Approach 1: Brute Force
     * For every subarray of size k, calculate sum and average.
     * 
     * Time Complexity: O(n * k)
     * Space Complexity: O(1)
     */
    public static double maxAvgSubBrute(int[] nums, int k) {
        double maxAvg = Double.NEGATIVE_INFINITY;
        int n = nums.length;

        for (int i = 0; i < n - k + 1; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += nums[j];
            }
            double avg = (double) sum / k;
            maxAvg = Math.max(avg, maxAvg);
        }
        return maxAvg;
    }

    /**
     * Approach 2: Optimal (Sliding Window)
     * Calculate sum of first k elements, then slide the window
     * by adding the next element and removing the first element.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static double maxAvgSubOptimal(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;

        // Sum of first window
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double maxAvg = (double) sum / k;

        // Slide the window
        for (int i = k; i < n; i++) {
            sum = sum + nums[i] - nums[i - k];
            double avg = (double) sum / k;
            maxAvg = Math.max(avg, maxAvg);
        }

        return maxAvg;
    }

    public static void main(String[] args) {
        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;

        System.out.println(maxAvgSubOptimal(nums, k)); // Output: 12.75
    }
}
