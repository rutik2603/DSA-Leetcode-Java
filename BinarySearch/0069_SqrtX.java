public class Sqrt_Day13_69 {

    // Approach 1: Brute Force
    // Time Complexity: O(sqrt(x))
    // Space Complexity: O(1)

    public static int mySqrt1(int x) {

        int ind = 0;

        for (long i = 1; i * i <= x; i++) {
            ind = (int) i;
        }

        return ind;
    }

    // Approach 2: Binary Search (Optimal)
    // Time Complexity: O(log x)
    // Space Complexity: O(1)

    public static int mySqrt(int x) {

        long l = 0, r = x;
        int ind = -1;

        while (l <= r) {

            long mid = l + (r - l) / 2;

            if (mid * mid <= x) {

                ind = (int) mid;
                l = mid + 1;

            } else {

                r = mid - 1;
            }
        }

        return ind;
    }

    public static void main(String[] args) {

        int x = 9;

        // Brute Force
        System.out.println(mySqrt1(x));

        // Binary Search
        System.out.println(mySqrt(x));
    }
}
