package RemoveDuplicatesFromSortedArray;

import java.util.LinkedHashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(nums));
    }

    //Optimized solution
    //i -> slow pointer (last unique position)
    //j -> fast pointer (scan array)
    //Time Complexity: O(n) since each element is visited once
    //Space Complexity: O(1) since no extra data structures are used and modifications are done in-place
    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int i = 0;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1;

    }

    //Brute Force Solution
    //Use a set to remove duplicates
    //Copy them back into the array
    //Time complexity: O(n)
    public static int removeDuplicatesBruteForce(int[] nums) {

        Set<Integer> set = new LinkedHashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int i = 0;
        for (int num : set) {
            nums[i++] = num;
        }

        return set.size();

    }

}
