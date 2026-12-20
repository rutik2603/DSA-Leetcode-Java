public class LengthOfLastWord_Day12_58 {

    // Brute Force Approach
    // Time Complexity: O(n)
    // Space Complexity: O(n)

    public static int lengthOfLastWordBrute(String s) {

        String[] arr = s.split(" ");
        String last = arr[arr.length - 1];

        return last.length();
    }

    // Optimal Approach
    // Time Complexity: O(n)
    // Space Complexity: O(1)

    public static int lengthOfLastWordOptimal(String s) {

        int count = 0;
        int i = s.length() - 1;

        // Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Count characters of the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }

    public static void main(String[] args) {

        String s = "fly me to the moon";

        System.out.println(lengthOfLastWordOptimal(s));
    }
}
