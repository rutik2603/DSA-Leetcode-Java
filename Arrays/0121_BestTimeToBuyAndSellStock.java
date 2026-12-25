/**
 * LeetCode 121. Best Time to Buy and Sell Stock
 * 
 * Approach: One Pass (Greedy)
 * - Track the minimum price seen so far.
 * - For each price, calculate profit if sold today.
 * - Keep updating the maximum profit.
 * 
 * Time Complexity: O(n) - Single traversal of the array
 * Space Complexity: O(1) - No extra space used
 */
public class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            // Update minimum price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            // Calculate profit if sold at current price
            int profit = prices[i] - minPrice;

            // Update maximum profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        int result = maxProfit(prices);
        System.out.println("Maximum Profit: " + result); // Output: 5
    }
}
