
public class BinarySearch_Day7_704 {

    // Brute Force Approach - Linear Search
    // Time Complexity: O(n)
    // Space Complexity: O(1)

    public static int binarySearchBrute(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // Optimal Approach - Binary Search
    // Time Complexity: O(log n)
    // Space Complexity: O(1)

    public static int binarySearchOptimal(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            else if (nums[mid] < target) {
                left = mid + 1;
            }

            else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {-1, 0, 3, 5, 9, 12};
        int target = 9;

        // Brute Force Result
        System.out.println("Brute Force: "
                + binarySearchBrute(nums, target));

        // Optimal Result
        System.out.println("Optimal: "
                + binarySearchOptimal(nums, target));
    }
}
