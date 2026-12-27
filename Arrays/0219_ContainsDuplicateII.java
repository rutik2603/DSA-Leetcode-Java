import java.util.HashMap;

/**
 * LeetCode 219. Contains Duplicate II
 * 
 * Problem: Return true if there are two distinct indices i and j
 * such that nums[i] == nums[j] and abs(i - j) <= k.
 */
public class ContainsDuplicateII_Day19_219 {

    /**
     * Approach 1: Brute Force
     * Check every pair (i, j) and verify the condition.
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public static boolean containsNearbyDuplicateBrute(int[] nums, int k) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j] && Math.abs(i - j) <= k) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Approach 2: Optimal (HashMap)
     * Store the last seen index of each number.
     * If the same number appears again within distance k, return true.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static boolean containsNearbyDuplicateOptimal(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                if (i - map.get(nums[i]) <= k) {
                    return true;
                }
            }
            map.put(nums[i], i);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 3};
        int k = 2;

        System.out.println(containsNearbyDuplicateOptimal(nums, k)); // Output: false
    }
}
