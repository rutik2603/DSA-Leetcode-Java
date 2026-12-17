
public class LongestCommonPrefix_Day9_14 {

    public static String longestCommonPrefix(String[] strs) {

        String s1 = strs[0];
        String ans = "";

        for (int i = 0; i < s1.length(); i++) {

            char ch1 = s1.charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (strs[j].length() <= i) {
                    return ans;
                }

                char ch2 = strs[j].charAt(i);

                if (ch1 != ch2) {
                    return ans;
                }
            }

            ans += ch1;
        }

        return ans;
    }

    public static void main(String[] args) {

        String[] strs = {"flower", "flo", "flowing"};

        System.out.println(longestCommonPrefix(strs));
    }
}

/*
Output:
flo

Time Complexity: O(n * m^2)
Space Complexity: O(m)

n = Number of strings
m = Length of the first string
*/
