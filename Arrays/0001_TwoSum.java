
import java.util.HashMap;

public class TwoSum {

    // Brute Force Approach
    public static int[] twoSumBrute(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1, -1};
    }

    // Optimal Approach using HashMap
    public static int[] twoSumOptimal(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if (map.containsKey(needed)) {
                return new int[] {map.get(needed), i};
            }

            map.put(nums[i], i);
        }

        return new int[] {-1, -1};
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        // Brute Force
        int[] ans1 = twoSumBrute(nums, target);

        System.out.println("Brute Force: " + ans1[0] + ", " + ans1[1]);

        // Optimal
        int[] ans2 = twoSumOptimal(nums, target);

        System.out.println("Optimal: " + ans2[0] + ", " + ans2[1]);
    }
}
