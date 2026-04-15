package TwoSum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {


        int[] nums = new int[] {2,7,11,15};
        System.out.println("answer is: " + Arrays.toString(twoSumHashMap(nums, 9)));
    }

    //Brute Force Solution
    //O(n^2) time complexity
    //Space Complexity: O(1) since result array -> O(1) since it is fixed size
    public static int[] twoSum(int[] nums, int target) {

        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }
        return result;
    }

    //HashMap Solution
    //O(n) - constant time complexity since we are doing single loop through nums
    public static int[] twoSumHashMap(int[] nums, int target) {

        Map<Integer, Integer> hashMap = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (hashMap.containsKey(target - nums[i])) {
                result[0] = i;
                result[1] = hashMap.get(target - nums[i]);
                return result;
            }
            hashMap.put(nums[i], i);
        }
        return result;
    }

}