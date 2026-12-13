
/*
LeetCode #217 - Contains Duplicate

Approach: HashSet

Time Complexity: O(n)
Space Complexity: O(n)

Pattern: Hashing
*/

import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        // Time Complexity: O(n)
        // Space Complexity: O(n)

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            if (set.contains(nums[i])) {
                return true;
            }
            else {
                set.add(nums[i]);
            }
        }

        return false;
    }
}
