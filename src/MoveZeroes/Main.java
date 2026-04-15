package MoveZeroes;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);
    }

    //Optimal Solution
    //Iterate through array, when you see a non-zero, place it at insertPos, increment insertPos, after that
    //fill remaining positions with 0
    //Time Complexity: O(n) since we are iterating overal all n elements
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static void moveZeroes(int[] nums) {

        int insertPosition = 0;

        //move non-zero elements forward
        for (int num : nums) {
            if (num != 0) {
                nums[insertPosition++] = num;
            }
        }

        //fill remaining with zeroes
        while (insertPosition < nums.length) {
            nums[insertPosition++] = 0;
        }

        System.out.println(Arrays.toString(nums));

    }

    //Create a new array
    //Copy all non-zero elements first
    //Fill the rest with 0s
    //Time Complexity: O(n)
    public static void moveZeroesBruteForce(int[] nums) {

        int[] temp = new int[nums.length];

        int index = 0;

        //fill non zero values
        for (int num : nums) {
            if (num != 0) {
                temp[index++] = num;
            }
        }

        //fill remaining values with zero
        while (index < nums.length) {
            temp[index++] = 0;
        }

        //copy array
        for (int i = 0; i < nums.length; i++) {
            nums[i] = temp[i];
        }

        System.out.println(Arrays.toString(nums));

    }

}
