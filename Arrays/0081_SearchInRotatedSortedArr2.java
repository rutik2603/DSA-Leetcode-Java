public class SearchInRotatedSortedArr2_Day16_81 {

    public static boolean search(int[] nums, int target) {

        int l = 0, r = nums.length - 1;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                return true;
            }

            else if (nums[l] == nums[mid] && nums[mid] == nums[r]) {
                l++;
                r--;
            }

            else if (nums[l] <= nums[mid]) {

                if (nums[l] <= target && target < nums[mid]) {
                    r = mid - 1;
                }
                else {
                    l = mid + 1;
                }
            }

            else if (nums[mid] <= nums[r]) {

                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                }
                else {
                    r = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int nums[] = {2, 5, 6, 0, 0, 1, 2};
        int target = 0;

        System.out.println(search(nums, target));
    }
}
