
/*
LeetCode #34 - Find First and Last Position
of Element in Sorted Array

Day 6

Approach 1: Brute Force
Time Complexity: O(n)
Space Complexity: O(1)

Approach 2: Optimal (Binary Search)
Time Complexity: O(log n)
Space Complexity: O(1)

Pattern: Binary Search
*/

import java.util.Arrays;

public class FirstAndLastOccu_Day6_34 {

    // Brute Force Approach
    public static int[] firstAndLastOccuBrute(int[] nums, int target) {

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int firstOccu = -1;
        int lastOccu = -1;

        // Find First Occurrence
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                firstOccu = i;
                break;
            }
        }

        // Find Last Occurrence
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] == target) {
                lastOccu = i;
                break;
            }
        }

        return new int[] { firstOccu, lastOccu };
    }

    // Optimal Approach - Binary Search
    public static int[] searchRange(int[] nums, int target) {

        // Time Complexity: O(log n)
        // Space Complexity: O(1)

        int l = 0;
        int r = nums.length - 1;

        int first = -1;
        int last = -1;

        // Find First Occurrence
        while (l <= r) {

            int mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                first = mid;
                r = mid - 1;
            }
            else if (nums[mid] < target) {
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }

        // Target Not Found
        if (first == -1) {
            return new int[] { -1, -1 };
        }

        // Find Last Occurrence
        int s = 0;
        int e = nums.length - 1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (nums[mid] == target) {
                last = mid;
                s = mid + 1;
            }
            else if (nums[mid] > target) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        return new int[] { first, last };
    }

    // Main Method
    public static void main(String[] args) {

        int[] nums = { 5, 7, 7, 8, 8, 10 };
        int target = 8;

        System.out.println("Brute Force: "
                + Arrays.toString(firstAndLastOccuBrute(nums, target)));

        System.out.println("Optimal: "
                + Arrays.toString(searchRange(nums, target)));
    }
}
