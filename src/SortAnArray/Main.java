package SortAnArray;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = {5,2,3,1};
        System.out.println(Arrays.toString(sorryArrayQuickSort(nums)));
        System.out.println(Arrays.toString(sortArrayInsertionSort(nums)));
        System.out.println(Arrays.toString(sortArraySelectionSort(nums)));
        System.out.println(Arrays.toString(sortArrayBubbleSort(nums)));
    }

    //MergeSort
    //Divide array into halves
    //Sort each half
    //Merge them back in sorted order
    //Time Complexity: O(n log n)
    public static int[] sorryArrayMergeSort(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    public static void mergeSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);

        merge(nums, left, mid, right);
    }

    public static void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            }
            else {
                temp[k++] = nums[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = nums[i++];
        }
        while (j <= right) {
            temp[k++] = nums[j++];
        }

        for (int p = 0; p < temp.length; p++) {
            nums[left + p] = temp[p];
        }

    }

    //QuickSort
    //Pick a pivot, place pivot in correct sorted position
    //Left = smaller, right = larger
    //recursively sort both sides
    //Time Complexity: O(n log n) in best case, O(n^2) in worst case
    //Space Complexity: O(log n)
    public static int[] sorryArrayQuickSort(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    public static void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivotIndex = partition(nums, left, right);

        quickSort(nums, left, pivotIndex - 1);
        quickSort(nums, pivotIndex + 1, right);
    }

    public static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];    //choose last element
        int i = left - 1;

        for (int j = left; j < right; j++) {
            if (nums[j] < pivot) {
                i++;
                swap(nums, i, j);
            }
        }

        swap(nums, i + 1, right);
        return i + 1;
    }

    //Insertion Sort
    //Build sorted portion one element at a time
//    [5, 2, 4]
//            → [5]
//            → insert 2 → [2,5]
//            → insert 4 → [2,4,5]
    //Time Complexity: O(n) if already sorted, worst: O(n^2)
    public static int[] sortArrayInsertionSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int key = nums[i];
            int j = i - 1;

            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }

            nums[j + 1] = key;
        }
        return nums;
    }

    //Selection sort
    //Repeatedly pick the smallest element and place it in the correct position
//              [4, 3, 2]
//            → pick 2 → [2,3,4]
//            → pick 3 → done
    //Time Complexity: O(n^2)
    public static int[] sortArraySelectionSort(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            swap(nums, i, minIndex);

        }
        return nums;

    }

    //Bubble sort
    //Swap adjacent elements if they're in wrong order
//              [5, 3, 2]
//            → [3,5,2]
//            → [3,2,5]
//            → [2,3,5]
    //Time Complexity: O(n^2)
    public static int[] sortArrayBubbleSort(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    swap(nums, j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
        return nums;

    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
