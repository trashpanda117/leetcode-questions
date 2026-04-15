package LongestSubstringWithoutRepeatingCharacters;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        String s = "abcabcbb";
        System.out.println("result is: " + lengthOfLongestSubstring(s));
    }

    //Fix a starting index i, expand j from i -> n, use a set to check for duplicates, stop when duplicate found
    //Time Complexity: O(n^2) since outer loop runs n times, inner loop runs up to n times
    //Space Complexity: O(n) since at each starting index i, you create a new HashSet and in the worst case the set can grow up to size n
    public static int lengthOfLongestSubstringBruteForce(String s) {

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            Set<Character> set = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);

                if (set.contains(c)) {
                    break;
                }

                set.add(c);
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }
        return maxLength;
    }

    //Use a sliding window with two pointers, expand window when no duplicates, shrink window when duplicate appears
    //Time Complexity: O(n) since we use two pointers and each character is added to the set once and removed from the set at most once
    //Space Complexity: O(n) since you use a hashset to store characters in the current window and set holds n characters in worst case
    public static int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

}
