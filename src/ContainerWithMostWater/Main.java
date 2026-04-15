package ContainerWithMostWater;

public class Main {

    public static void main(String[] args) {

        int[] heights = new int[] {1,8,6,2,5,4,8,3,7};
        System.out.println("result is: " + maxArea(heights));
    }

    //Brute Force Solution
    //Time Complexity: O(n^2) since outer loop runs n times and inner loops runs up to n times
    //Space Complexity: O(1) since we use a few variables and no extra data structures
    public static int maxAreaBruteForce(int[] height) {

        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int h = Math.min(height[i], height[j]);
                int w = j - i;
                maxArea = Math.max(maxArea, h * w);
            }
        }
        return maxArea;
    }

    //Optimal Solution Using Two Pointers
    //Time Complexity: O(n)
    public static int maxArea(int[] height) {

        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {

            int h = Math.min(height[left], height[right]);
            int w = right - left;
            maxArea = Math.max(maxArea, h * w);

            if (height[left] < height[right]) {
                left++;
            }
            else {
                right--;
            }
        }
        return maxArea;
    }

}
