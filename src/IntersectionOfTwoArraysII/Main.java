package IntersectionOfTwoArraysII;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        int[] nums1 = {4,9,5};
        int[] nums2 = {9,4,9,8,4};
        System.out.println(Arrays.toString(intersect(nums1, nums2)));
    }

    //Optimized Solution (HashMap)
    //Count frequency of elements in one array, traverse the other array and match
    //Time Complexity: O(m + n)
    //O(n) is used when depending on a single input of size n
    //n = nums1.length, m = nums2.length
    //O(m + n) is used when depending on two independent inputs of sizes m and n
    //Space Complexity: O(n) since in worst case: all elements unique -> O(n)
    public static int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        //count elements in num1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        //match with nums2
        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) > 0) {
                result.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        int[] arrResult = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            arrResult[i] = result.get(i);
        }
        return arrResult;
//        return result.stream().mapToInt(Integer::intValue).toArray();
//        return result.stream().mapToInt(i -> i).toArray();

    }

}
