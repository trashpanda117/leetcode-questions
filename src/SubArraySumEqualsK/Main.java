package SubArraySumEqualsK;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        int[] nums = {1,2,3};
        System.out.println(subArraySum(nums, 3));
    }

    //Optimal solution
    //keep running sum, store how many times each sum has occurred
    //for each index, check if sum - k exists in map
    //Time Complexity: O(n), loop runs once -> O(n), hashmap operations -> O(1)
    //Space Complexity: O(n) since we are using hashmap to store prefix nums and their frequencies
    public static int subArraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); //important

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;

            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;

    }

    //Brute force solution
    //Fix starting index i, expand j from i->n, keep a running sum, if sum == k -> increment count
    //Time Complexity: O(n^2), Outer loop -> n, inner loop -> n
    //Space Complexity: O(1) since the only variables used are count and sum
    public static int subArraySumBruteForce(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum += nums[j];

                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

}
