package HappyNumber;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        System.out.println(isHappy(19));
    }

    //Brute Force Approach (Using Set)
    //Keep computing next number, store previously seen numbers, if we see a number again -> cycle -> not happy
    //Time Complexity:
        //d = number of digits
        //each step, compute next -> O(d)
        //Number of iterations: Bounded (numbers shrink quickly)
        //O(log n)
    //Space Complexity: store previously seen numbers in a hashset, number of unique values before a cycle is bounded (small constant)
        //O(log n) in theory but O(1) in practice since the size is very small and bounded
    public static boolean isHappy(int n) {

        Set<Integer> seen = new HashSet<>();

        while (n != 1) {
            if (seen.contains(n)) {
                return false;
            }

            seen.add(n);
            n = getNext(n);
        }

        return true;

    }

    public static int getNext(int n) {

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }

        return sum;

    }

}
