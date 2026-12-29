import java.util.HashMap;

/**
 * LeetCode 560. Subarray Sum Equals K
 * 
 * Problem: Given an array of integers nums and an integer k,
 * return the total number of subarrays whose sum equals to k.
 */
public class SubarraySumEqualsK_Day21_560 {

    /**
     * Approach 1: Brute Force
     * For every starting index i, keep adding elements
     * and count when sum == k.
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public static int subSumBrute(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Approach 2: Optimal (Prefix Sum + HashMap)
     * Store frequency of prefix sums in HashMap.
     * If (currSum - k) exists in map, it means a subarray
     * with sum k exists ending at current index.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static int subSumOptimal(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case: empty prefix

        int count = 0;
        int currSum = 0;

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            int prevSum = currSum - k;

            if (map.containsKey(prevSum)) {
                count += map.get(prevSum);
            }

            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, -1, 0};
        int k = 0;

        System.out.println(subSumOptimal(nums, k)); // Output: 3
    }
}
