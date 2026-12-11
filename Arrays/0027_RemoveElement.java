
import java.util.ArrayList;

public class RemoveElement_Day3_27 {

    /*
     * LeetCode #27 - Remove Element
     *
     * Brute Force:
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *
     * Optimal (Two Pointers):
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    // Brute Force Approach
    public static int removeEleBrute(int[] nums, int val) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : nums) {
            if (num != val) {
                list.add(num);
            }
        }

        // Copy remaining elements back into original array
        for (int i = 0; i < list.size(); i++) {
            nums[i] = list.get(i);
        }

        return list.size();
    }

    // Optimal Approach - Two Pointers
    public static int removeEleOptimal(int[] nums, int val) {

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != val) {
                nums[j++] = nums[i];
            }
        }

        return j;
    }

    public static void main(String[] args) {

        int[] nums = {3, 2, 2, 3};
        int val = 3;

        int k = removeEleOptimal(nums, val);

        System.out.println("New Length: " + k);

        System.out.print("Updated Array: ");

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
