import java.util.Arrays;
import java.util.HashSet;

// LeetCode 349: Intersection of Two Arrays
// Day 24

public class IntersectionOfTwoArrays_Day24_349 {

    // Approach: HashSet
    // 1. Store all unique elements of nums1 in a set
    // 2. Traverse nums2, if element is present in set,
    //    add it to result set and remove it to avoid duplicates
    // 3. Convert result set to array
    //
    // Time Complexity: O(n + m)
    // n = nums1.length, m = nums2.length
    // Space Complexity: O(n + k)
    // k = number of common elements
    public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> set1 = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            if (set.contains(nums2[i])) {
                set1.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }

        int[] arr = new int[set1.size()];
        int a = 0;
        for (int num : set1) {
            arr[a++] = num;
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        System.out.println(Arrays.toString(intersection(nums1, nums2)));
        // Output: [2]
    }
}
