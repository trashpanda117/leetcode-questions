package TwoSumII;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {2,7,11,15};
        System.out.println("result is: " + Arrays.toString(twoSum(nums, 9)));
    }

    //Brute Force Solution
    //Time Complexity: O(n^2)
    public static int[] twoSumBruteForce(int[] numbers, int target) {

        int[] result = new int[2];

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    result[0] = i + 1;
                    result[1] = j + 1;
                    return result;
                }
            }
        }
        return result;
    }

    //Optimal Solution - Two Pointer
    //Time Complexity: O(n)
    public static int[] twoSum(int[] numbers, int target) {

        int[] result = new int[2];

        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {

            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                result[0] = left + 1;
                result[1] = right + 1;
                return result;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        return result;

    }

}
