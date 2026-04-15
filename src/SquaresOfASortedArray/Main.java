package SquaresOfASortedArray;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = {-4,-1,0,3,10};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }

    //Optimized solution, two pointers
    //left = 0, right = n - 1, create result array from the end, compare nums[left]^2 vs nums[right]^2, place larger value at end
    //Time complexity: O(n) due to single pass through array
    //Space Complexity: O(n) since result[] array stores the squared numbers
    public static int[] sortedSquares(int[] nums) {

        int[] result = new int[nums.length];

        int left = 0;
        int right = nums.length - 1;
        int index = nums.length - 1;

        while (left <= right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[index--] = leftSquare;
                left++;
            }
            else {
                result[index--] = rightSquare;
                right--;
            }
        }
        return result;

    }

    //Brute Force (ish) solution
    //Time Complexity: O(n log n)
    //Space Complexity: O(log n) for sorting
    public static int[] sortedSquaresBruteForce(int[] nums) {

        for (int i = 0; i < nums.length; i++) { //O(n)
            nums[i] = nums[i] * nums[i];
        }

        Arrays.sort(nums); //O(n log n)

        return nums;

    }

}
