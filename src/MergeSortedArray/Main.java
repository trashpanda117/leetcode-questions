package MergeSortedArray;

public class Main {

    public static void main(String[] args) {

        int[] nums1 = {1,2,3,0,0,0};
        int[] nums2 = {2,5,6};
        merge(nums1, 3, nums2, 3);
    }

    //Optimal Solution (Two pointers from end)
    //Fill nums1 from the back to avoid overwriting existing values in nums1
    //i = m - 1 -> last valid element in nums1
    //j = n - 1 -> last element in nums2
    //k = m + n - 1 -> last position in nums1
    //Time Complexity: O(m + n) since each element in nums1 and nums2 is considered once
    //Space Complexity: O(1) since no extra arrays or data structures are used
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            }
            else {
                nums1[k--] = nums2[j--];
            }

        }

        //copy remaining nums2 elements
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }

    }

}
