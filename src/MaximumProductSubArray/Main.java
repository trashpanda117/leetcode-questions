package MaximumProductSubArray;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {2,3,-2,4};
        System.out.println("Max Product is: " + maxProductOptimalSolution(nums));
    }

    //Brute Force Solution
    //Time Complexity: O(n^2) since we have an outer loop and an inner loop
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static int maxProduct(int[] nums) {

        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currentProduct = 1;
            for (int j = i; j < nums.length; j++) {
                currentProduct *= nums[j];
                maxProduct = Math.max(maxProduct, currentProduct);
            }
        }
        return maxProduct;
    }

    //Optimal Solution
    //Time Complexity: O(n) since the loop runs once per element in the array
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static int maxProductOptimalSolution(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int max = nums[0];
        int min = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int current = nums[i];
            int temp = Math.max(current, Math.max(max * current, min * current));
            min = Math.min(current, Math.min(max * current, min * current));
            max = temp;

            result = Math.max(result, max);
        }
        return result;
    }

}
