package ProductOfArrayExceptSelf;

import java.util.Arrays;

public class Main {

    public static void main(String[] main) {

        int[] nums = new int[] {1,2,3,4};
        System.out.println("product is: " + Arrays.toString(productExceptSelfOptimalSolution(nums)));
    }

    //Brute Force
    //O(n^2) time complexity
    public static int[] productExceptSelf(int[] nums) {

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    product *= nums[j];
                }
            }
            result[i] = product;
        }
        return result;
    }

    //Optimal Solution
    //Time Complexity: O(n) since we do two linear passes
    //Space Complexity: O(n) since we are using an array to store output
    public static int[] productExceptSelfOptimalSolution(int[] nums) {

        int[] result = new int[nums.length];

        //Step 1: Left Products
        result[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        //Step 2: Right Products
        int rightProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] *= rightProduct;
            rightProduct *= nums[i];
        }
        return result;
    }

}
