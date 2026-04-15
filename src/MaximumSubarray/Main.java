package MaximumSubarray;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println("max sum is: " + maxSubArrayOptimalSolution(nums));
    }

    //Brute Force Solution
    //Time Complexity: O(n^2) since outer loop runs for each starting index and inner loop runs from i to n - 1
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static int maxSubArray(int[] nums) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];
                maxSum = Math.max(maxSum, currentSum);
            }
        }
        return maxSum;
    }

    //Optimal Solution
    //Kadane's algorithm, at each position the algorithm decides whether it is more beneficial to start a new
    //sub array or to extend the current sub array
    //Time Complexity: O(n) since the loop runs once per element in the array
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static int maxSubArrayOptimalSolution(int[] nums) {

        int currentSum = nums[0];
        int maximumSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maximumSum = Math.max(maximumSum, currentSum);
        }
        return maximumSum;
    }
}
