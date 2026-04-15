package AddDigits;

public class Main {

    public static void main(String[] args) {

        System.out.println(addDigitsBruteForce(38));
    }

    //keep extracting digits, summing them, repeat until result < 10
    //Time Complexity: O(log n) since each iteration reduces the number significantly
    //Space Complexity: O(1) since we are only using a few variables and no extra data structures
    public static int addDigitsBruteForce(int num) {

        while (num >= 10) {

            int sum = 0;

            while (num > 0) {

                sum += num % 10;
                num /= 10;

            }

            num = sum;

        }

        return num;

    }

    //Optimal Solution
    //Math Trick: Digital Root, the digital root of a non-negative integer n is the single-digit value obtained
    //by repeatedly summing its digits
    //Time Complexity: O(1)
    public static int addDigits(int num) {
        if (num == 0) {
            return num;
        }
        else {
            return 1 + (num - 1) % 9;
        }
    }


}
