
/*
LeetCode #35 - Search Insert Position
Day 4

Approach 1: Brute Force (Linear Search)
Time Complexity: O(n)
Space Complexity: O(1)

Approach 2: Optimal (Binary Search)
Time Complexity: O(log n)
Space Complexity: O(1)

Pattern: Binary Search
*/

public class SearchInsertPosition_Day4_35 {

    // Brute Force Approach
    public static int searchInsertBrute(int[] nums, int target) {

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] >= target) {
                return i;
            }
        }

        return nums.length;
    }

    // Optimal Approach - Binary Search
    public static int searchInsertOptimal(int[] nums, int target) {

        // Time Complexity: O(log n)
        // Space Complexity: O(1)

        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            else if (nums[mid] > target) {
                r = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }

        return l;
    }
}
