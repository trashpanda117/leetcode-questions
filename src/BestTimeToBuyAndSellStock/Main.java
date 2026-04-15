package BestTimeToBuyAndSellStock;

public class Main {

    public static void main(String[] args) {

        int[] prices = new int[] {7,1,5,3,6,4};
        System.out.println("max profit is: " + maxProfitOptimal(prices));
    }

    //Brute Force Solution
    //O(n^2)
    public static int maxProfit(int[] prices) {

        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                maxProfit = Math.max(prices[j] - prices[i], maxProfit);
            }
        }
        return maxProfit;
    }

    //Optimal Solution
    //Time Complexity: O(n) since we traverse the array once
    //Space Complexity: O(1) since we only use a few variables and no extra data structures
    public static int maxProfitOptimal(int[] prices) {

        int minimumPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minimumPrice) {
                minimumPrice = price;
            }
            else {
                maxProfit = Math.max(price - minimumPrice, maxProfit);
            }
        }
        return maxProfit;
    }

}
