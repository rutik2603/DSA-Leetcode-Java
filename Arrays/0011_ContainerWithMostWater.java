
public class ContainerWithMostWater_Day10_11 {

    // Optimal Approach (Two Pointers)
    // Time Complexity: O(n)
    // Space Complexity: O(1)

    public static int maxArea(int[] height) {

        int l = 0, r = height.length - 1;
        int maxArea = 0;

        while (l < r) {

            int hei = Math.min(height[l], height[r]);
            int wid = r - l;

            int area = hei * wid;

            maxArea = Math.max(area, maxArea);

            if (height[l] <= height[r]) {
                l++;
            } else {
                r--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {

        int height[] = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println(maxArea(height));
    }
}
