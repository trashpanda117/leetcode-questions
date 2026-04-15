package TrappingRainWater;

public class Main {

    public static void main(String[] args) {

        int[] nums = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(nums));
    }

    //Optimal Solution
    //At any index i, water trapped is: min(maxLeft[i], maxRight[i]) - height[i]
    //water depends on the shorter side, if height[left] < height[right], we know left side is limiting factor
    //Time complexity: O(n)
    //Space complexity: O(1)
    public static int trap(int[] height) {

        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                }
                else {
                    water += leftMax - height[left];
                }
                left++;
            }
            else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                }
                else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }

}
