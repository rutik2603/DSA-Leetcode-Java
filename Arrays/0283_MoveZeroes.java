
import java.util.Arrays;

public class MoveZeroToEnd_Day14_283 {

    // Brute Force Approach
    // Time Complexity: O(n)
    // Space Complexity: O(n)

    public static void moveZeroBrute(int nums[]) {

        int arr[] = new int[nums.length];
        int j = 0;

        // Store all non-zero elements
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                arr[j++] = nums[i];
            }
        }

        // Copy elements back to original array
        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i];
        }

        System.out.println(Arrays.toString(nums));
    }

    // Optimal Approach
    // Time Complexity: O(n)
    // Space Complexity: O(1)

    public static void moveZeroOptimal(int nums[]) {

        int j = 0;

        // Move all non-zero elements to the beginning
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j++] = nums[i];
            }
        }

        // Fill remaining positions with zeros
        while (j < nums.length) {
            nums[j++] = 0;
        }

        System.out.println(Arrays.toString(nums));
    }

    public static void main(String args[]) {

        int nums[] = {0, 0, 1, 0, 3, 0, 5};

        moveZeroOptimal(nums);
    }
}
