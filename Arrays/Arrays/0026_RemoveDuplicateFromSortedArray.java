
import java.util.ArrayList;

public class RemoveDupliFromSortedArr_26 {

    // Brute Force Approach
    public static int removeDupliBrute(int nums[]) {

        if (nums.length == 0) {
            return 0;
        }

        ArrayList<Integer> list = new ArrayList<>();

        list.add(nums[0]);

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                list.add(nums[i]);
            }
        }

        for (int i = 0; i < list.size(); i++) {
            nums[i] = list.get(i);
        }

        return list.size();
    }

    // Optimal Approach (Two Pointers)
    public static int removeDupliOptimal(int nums[]) {

        if (nums.length == 0) {
            return 0;
        }

        int i = 0, j = 1;

        while (j < nums.length) {

            if (nums[i] == nums[j]) {
                j++;
            } else {
                i++;
                nums[i] = nums[j];
                j++;
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        int nums[] = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        int k = removeDupliBrute(nums);

        System.out.println("Unique Elements Count: " + k);

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
