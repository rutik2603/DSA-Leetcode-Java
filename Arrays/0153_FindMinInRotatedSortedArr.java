// LeetCode 153: Find Minimum in Rotated Sorted Array
// Day 25

public class FindMinInRotatedSortedArr_Day25_153 {

    // Approach: Binary Search
    // Compare arr[mid] with arr[r] to find which side
    // contains the minimum element
    // If arr[mid] > arr[r], minimum is in right half
    // Else, minimum is in left half including mid
    //
    // Time Complexity: O(log n)
    // Space Complexity: O(1)
    public static int minimum(int[] arr) {
        int l = 0, r = arr.length - 1;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (arr[mid] > arr[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return arr[r];
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};

        System.out.println(minimum(arr));
        // Output: 0
    }
}
