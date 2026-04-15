package FindMinimumInRotatedSortedArray;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {3,4,5,1,2};
        System.out.println("minimum in rotated sorted array is: " + findMin(nums));

        int[] nums1 = new int[] {4,5,6,7,0,1,2};
        System.out.println("minimum in rotated sorted array is: " + findMin(nums1));

    }

    //Optimal Solution
    //Time Complexity: O(log n) because for each iteration cuts the search space roughly in half
    //Space Complexity: O(1) since we only use a few variables and no extra data structures are used
    public static int findMin(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;

            //Minimum is in the right half
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            }
            //Minimum is in the left half (including mid)
            else {
                right = mid;
            }
        }
        return nums[left];
    }

}
