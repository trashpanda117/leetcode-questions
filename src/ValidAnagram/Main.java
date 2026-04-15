package ValidAnagram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println(isAnagramHashMap("anagram", "nagaram"));
    }

    //Optimized Solution
    //Count how many times each character appears, compare counts
    //Time Complexity: O(n) due to single pass through
    //Space Complexity: O(1) due to fixed array size
    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;

    }

    //Optimized Solution using hashmap
    //Time Complexity: O(n)
    //Space Complexity: O(n)
    public static boolean isAnagramHashMap(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            if (!map.containsKey(c)) {
                return false;
            }

            map.put(c, map.get(c) - 1);

            if (map.get(c) == 0) {
                map.remove(c);
            }

        }

        return map.isEmpty();

    }

    //Brute Force Solution (Sorting)
    //Sort both strings and compare them
    //Time Complexity: O(n log n) due to sorting
    //Space Complexity: O(n) since arr1 and arr2 are O(n) each
    public static boolean isAnagramBruteForce(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        char[] arr1 = s.toCharArray();  //O(n)
        char[] arr2 = t.toCharArray();  //O(n)

        Arrays.sort(arr1);  //O(n log n)
        Arrays.sort(arr2);  //O(n log n)

        return Arrays.equals(arr1, arr2);

    }

}
