package BinarySearch;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {-1,0,3,5,9,12};
        int target = 9;
        System.out.println("binary search index result is: " + search(nums, target));
    }

    //Optimal Solution
    //Time Complexity: O(log n) because for each iteration cuts the search space roughly in half
    //Space Complexity: O(1) since we don't use recursion or extra data structures
    public static int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length;

        while (left < right) {

            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid;
            }
        }
        return -1;
    }

}
