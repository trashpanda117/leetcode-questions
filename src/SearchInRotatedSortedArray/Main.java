package SearchInRotatedSortedArray;

public class Main {

    public static void main(String[] args) {

        int[] nums = new int[] {4,5,6,7,0,1,2};
        System.out.println("first answer is: " + search(nums, 0));
    }

    //Optimal Solution
    //Time Complexity: O(log n) because for each iteration cuts the search space roughly in half
    public static int search(int[] nums, int target) {

        if (nums == null || nums.length == 0) {
            return -1;
        }

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            //Left half is sorted
            if (nums[left] <= nums[mid]) {

                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                }
                else {
                    left = mid + 1;
                }
            }
            //Right half is sorted
            else {

                if (target <= nums[right] && target > nums[mid]) {
                    left = mid + 1;
                }
                else {
                    right = mid - 1;
                }
            }

        }
        return -1;

    }

}
