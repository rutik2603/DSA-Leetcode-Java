
public class SearchInRotatedSortedArr_Day8_33 {

    public static int search(int[] nums, int target) {

        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            // Check if target is found
            if (nums[mid] == target) {
                return mid;
            }

            // Check if left half is sorted
            else if (nums[l] <= nums[mid]) {

                // Check if target lies in the left half
                if (nums[l] <= target && target < nums[mid]) {
                    r = mid - 1;
                } 
                else {
                    l = mid + 1;
                }
            }

            // Otherwise, right half is sorted
            else if (nums[mid] <= nums[r]) {

                // Check if target lies in the right half
                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                } 
                else {
                    r = mid - 1;
                }
            }
        }

        // Target not found
        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 6;

        System.out.println(search(nums, target));
    }
}

/*
Output:
2

Time Complexity: O(log n)
Space Complexity: O(1)

Approach:
Binary Search

Note:
Assumes all elements in the rotated sorted array are distinct.
*/
