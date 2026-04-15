package GroupAnagrams;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(groupAnagramsModified(strs));
    }

    //Optimal Solution
    //Create a HashMap<String, List<String>> and for each word sort it -> key and add original word to map
    //Time Complexity: O(n * k log k)
    //n = number of strings
    //k = average length of each strings
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();   //O(k)
            Arrays.sort(chars);                 //O(k log k)
            String key = new String(chars);     //O(k)

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());

    }

    //Optimal Solution without using compute if absent
    //Time Complexity:
        //char[] chars = str.toCharArray(); → O(k), where k = length of the string
        //Arrays.sort(chars) → O(k log k)
        //new String(chars) → O(k)
        //map.putIfAbsent() and map.get() → O(1) average
        //if there are n strings, each of maximum length k, then Total time=n×(O(klogk)+O(k))=O(nklogk)
        //O(n k log k)
    //Space Complexity: HashMap<String, List<String>> stores all strings, grouped by sorted key:
                        //Keys: up to n unique sorted strings → O(nk) space
                        //Values: all original strings → O(nk) space
                        //char[] chars for sorting each string → O(k) temporary space per iteration
    //O(n k)
    public static List<List<String>> groupAnagramsModified(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);

        }

        return new ArrayList<>(map.values());

    }

}
