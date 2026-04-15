package ClimbingStairs;

public class Main {

    public static void main(String[] args) {

        System.out.println(climbStairs(6));
        System.out.println(climbStairs(4));
    }

    //Brute Force Recursion Solution
    //Time Complexity: O(2^n)
    //Fibonacci problem F(n) = F(n-1) + F(n-2)
    //Space Complexity: O(n) since recursion stack depth: max depth = n
    public static int climbStairsBruteForce(int n) {

        if (n <= 2) {
            return n;
        }
        else {
            return climbStairsBruteForce(n - 1) + climbStairsBruteForce(n - 2);
        }

    }

    //Optima Solution
    //Dynamic Programming
    //Time Complexity: O(n)
    //Space Complexity: O(1) since we are only storing a couple of variables and not using array or recursion
    public static int climbStairs(int n) {

        if (n <= 2) {
            return n;
        }
        else {

            int prev2 = 1; //ways(1)
            int prev1 = 2; //ways(2)

            for (int i = 3; i <= n; i++) {
                int curr = prev1 + prev2;
                prev2 = prev1;
                prev1 = curr;
            }
            return prev1;
        }
    }

}
