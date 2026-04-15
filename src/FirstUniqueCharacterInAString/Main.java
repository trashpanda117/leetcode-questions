package FirstUniqueCharacterInAString;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println(firstUniqChar("leetcode"));
    }

    //Optimized Solution
    //Using hashmap, store char with frequency and check which char has a frequency of 1
    //Time complexity: O(n), first loop -> O(n), second loop -> O(n)
    //Space Complexity: O(n) since we store character frequencies in a HashMap and in the worst case (all unique characters), you can store up to n entries
    public static int firstUniqChar(String s) {

        Map<Character, Integer> map = new HashMap<>();

        //store frequency
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        //get first char with frequency 1
        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;

    }

}
