package PowerOfThree;

public class Main {

    public static void main(String[] args) {

        System.out.println(isPowerOfThree(27));
        System.out.println(isPowerOfThree(33));
    }

    //Brute Force (Repeated Division)
    //Keep dividing n by 3 as long as it's divisible
    //If you end up at 1, then it's a power of 3
    //TimeComplexity: O(log3n), each iteration divides n by 3, number of steps = how many times you can divide by 3
    //Space Complexity: O(1) since no extra data structures and only a few variables
    public static boolean isPowerOfThree(int n) {

        if (n <= 0) {
            return false;
        }

        while (n % 3 == 0) {
            n /= 3;
        }

        return n == 1;

    }

}
