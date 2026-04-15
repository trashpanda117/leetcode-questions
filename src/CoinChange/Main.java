package CoinChange;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] coins = {1,2,5};

        System.out.println(coinChange(coins, 11));
    }

    //Optimal Solution
    //For each amount, try every coin and take the minimum
    //dp[i] = min(dp[i], dp[i-coin] + 1)
    //Time Complexity: O(amount x number of coins) since outer loop (for (i = 1 → amount)) runs amount times and inner loop (for (coin : coins)) runs n times (n = number of coins)
    //Time Complexity is also known as O(A * n)
    //Space Complexity: O(amount)
    public static int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        //initialize with "infinity"
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];

    }

    //Brute Force Solution (Recursion)
    //For each coin, subtract it from the amount and recurse
    //Time Complexity: O(k^amount)
    public static int coinChangeBruteForce(int[] coins, int amount) {

        int result = helper(coins, amount);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    public static int helper(int[] coins, int amount) {

        if (amount == 0) {
            return 0;
        }
        if (amount < 0) {
            return Integer.MAX_VALUE;
        }

        int min = Integer.MAX_VALUE;

        for (int coin : coins) {
            int result = helper(coins, amount - coin);
            if (result != Integer.MAX_VALUE) {
                min = Math.min(min, result + 1);
            }
        }

        return min;

    }

}
