package LongestIncreasingSubsequence;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = {10,9,2,5,3,7,101,18};
        System.out.println(lengthOfLIS(nums));
    }

    //Optimal Solution (Dynamic Programming)
    //dp[i] = length of LIS ending at index i
    //For each i, look at all previous j < i: if nums[i] > nums[j], we can extend the subsequence
    //Time Complexity: O(n^2) since we have two nested loops
    //Space Complexity: O(n) since we use an array of size n and dp[i] = lenght of LIS ending at index i
    public static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // each element alone is length 1

        int max = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    //Brute Force (recursion)
    //Take the current number (if it's increasing) or skip it
    //You track the previous number to ensure the sequence stays increasing
    //Time complexity: O(2^n)
    public static int lengthOfLISBruteForce(int [] nums) {

        return helper(nums, 0, Integer.MIN_VALUE);
    }

    public static int helper(int[] nums, int index, int prev) {

        if (index == nums.length) {
            return 0;
        }

        //skip
        int notTake = helper(nums, index + 1, prev);

        //take (if increasing)
        int take = 0;
        if (nums[index] > prev) {
            take = 1 + helper(nums, index + 1, nums[index]);
        }

        return Math.max(take, notTake);
    }

}
