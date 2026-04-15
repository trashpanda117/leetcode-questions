package ContainsDuplicate;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        int[] nums = {1,2,3,1};
        System.out.println(containsDuplicateOptimal(nums));
    }

    //Brute Force Solution
    //Time Complexity: O(n^2)
    //Space Complexity: O(1) since we are not using extra data structures
    public static boolean containsDuplicate(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    //Optimal Solution
    //Time Complexity: O(n) since loop runs n times
    //Space Complexity: O(n) since we store elements in a hashset and in worst case (no duplicates), we store all n elements
    public static boolean containsDuplicateOptimal(int[] nums) {

        Set<Integer> hashSet = new HashSet<>();
        for (int num : nums) {
            if (hashSet.contains(num)) {
                return true;
            }
            else {
                hashSet.add(num);
            }
        }
        return false;
    }



}
