
/*
 * LeetCode #242 - Valid Anagram
 * Day 11
 *
 * Approach 1: Brute Force
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 *
 * Approach 2: Optimal (HashMap)
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 *
 * Pattern: Character Frequency Counting
 */

import java.util.HashMap;

public class ValidAnagram_Day11_242 {

    // Approach 1: Brute Force
    public static boolean validAnagramBrute(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {

            int cnt1 = 0;
            int cnt2 = 0;

            for (int j = 0; j < s1.length(); j++) {
                if (s1.charAt(i) == s1.charAt(j)) {
                    cnt1++;
                }
            }

            for (int k = 0; k < s2.length(); k++) {
                if (s1.charAt(i) == s2.charAt(k)) {
                    cnt2++;
                }
            }

            if (cnt1 != cnt2) {
                return false;
            }
        }

        return true;
    }

    // Approach 2: Optimal (HashMap)
    public static boolean validAnagramOptimal(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Count character frequency in first string
        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrease frequency using second string
        for (int i = 0; i < s2.length(); i++) {

            char ch = s2.charAt(i);

            if (!map.containsKey(ch)) {
                return false;
            }

            map.put(ch, map.get(ch) - 1);
        }

        // Check remaining frequencies
        for (int freq : map.values()) {

            if (freq != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        System.out.println("Brute Force: "
                + validAnagramBrute(s1, s2));

        System.out.println("Optimal: "
                + validAnagramOptimal(s1, s2));
    }
}
