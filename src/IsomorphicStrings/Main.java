package IsomorphicStrings;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println(isIsomorphic("egg", "add"));
        System.out.println(isIsomorphic("f11", "b23"));
    }

    //Optimized Solution (Using HashMap)
    //Track mapping from s -> t
    //Ensure mapping is: consistent and one-to-one
    //Time Complexity: O(n) single pass through string
    //Space Complexity: O(n) since we use two hashmaps and if all characters are unique, we store up to n entries in each map
    public static boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Character> mapST = new HashMap<>();
        Map<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if (mapST.containsKey(c1)) {
                if (mapST.get(c1) != c2) {
                    return false;
                }
            }
            else {
                mapST.put(c1, c2);
            }

            if (mapTS.containsKey(c2)) {
                if (mapTS.get(c2) != c1) {
                    return false;
                }
            }
            else {
                mapTS.put(c2, c1);
            }

        }

        return true;

    }

}
