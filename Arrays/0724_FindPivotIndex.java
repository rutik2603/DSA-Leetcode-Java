
public class FindPivotIndex {

    // Brute Force Approach
    // Time Complexity: O(n^2)
    // Space Complexity: O(1)

    public static int pivot(int nums[]) {

        for (int i = 0; i < nums.length; i++) {

            int leftSum = 0;
            int rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }

            for (int j = i + 1; j < nums.length; j++) {
                rightSum += nums[j];
            }

            if (leftSum == rightSum) {
                return i;
            }
        }

        return -1;
    }

    // Optimal Approach
    // Time Complexity: O(n)
    // Space Complexity: O(1)

    public static int pivotOptimal(int nums[]) {

        int totSum = 0;
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            totSum += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {

            int right = totSum - left - nums[i];

            if (left == right) {
                return i;
            }

            left += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        int nums[] = {1, 7, 3, 6, 5, 5, 6};

        System.out.println(pivotOptimal(nums));
    }
}
