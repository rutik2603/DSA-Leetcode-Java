import java.util.Arrays;

public class TwoSum2Sorted_Day15_167 {

    public static int[] twoSum(int numbers[], int target) {

        int l = 0, r = numbers.length - 1;

        while (l < r) {

            if (numbers[l] + numbers[r] == target) {
                return new int[]{l + 1, r + 1};
            }
            else if (numbers[l] + numbers[r] > target) {
                r--;
            }
            else {
                l++;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int numbers[] = {2, 7, 11, 15};
        int target = 13;

        System.out.println(Arrays.toString(twoSum(numbers, target)));
    }
}
