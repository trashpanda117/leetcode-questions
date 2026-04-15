package ValidPalindrome;

public class Main {

    public static void main(String[] args) {

        System.out.println(isPalindrome("race a car"));
    }

    //Optimal Solution (Two pointers)
    //Time Complexity O(n) since each character visited at most once
    public static boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            //skip non-alphanumeric
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            //compare characters
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;

        }

        return true;

    }

    //Brute Force Solution
    //Time Complexity: O(n)
    //Space Complexity: O(n) since the arrays are size n in total
    public static boolean isPalindromeBruteForce(String s) {

        StringBuilder cleaned = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        String original = cleaned.toString();
        String reversed = new StringBuilder(original).reverse().toString();

        return original.equals(reversed);

    }

}
