package GSIPAddress;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        String[] lines = {
                "10.0.0.1 - GET 2020-08-24",
                "10.0.0.1 - GET 2020-08-24",
                "10.0.0.2 - GET 2020-08-20",
                "10.0.0.2 - GET 2020-08-20"
        };
        System.out.println(mostFrequentIP(lines));
    }

    //Optimized Approach (HashMap)
    //Use a hashmap to count frequencies in one pass
    //Find max frequency
    //Collect all IPs with that frequency
    //Sort and join
    //Time Complexity: O(n log n)
        //1. Build map -> O(n)
        //2. Find max -> O(n)
        //3. Collect results -> O(n)
        //4. Sort result list -> O(k log k)
        //(k = number of tied IPs, worst case k = n)
    //Space Complexity: O(n), hashmap stores all unique IPs, result list
    public static String mostFrequentIP(String[] lines) {
        Map<String, Integer> map = new HashMap<>();

        //Step 1: count frequencies
        for (String line : lines) {
            String ip = line.split(" ")[0];
            map.put(ip, map.getOrDefault(ip, 0) + 1);
        }

        //Step 2: find max frequency
        int maxCount = 0;
        for (int count : map.values()) {
            maxCount = Math.max(maxCount, count);
        }

        //Step 3: collect all IPs with max frequency
        List<String> result = new ArrayList<>();
        for (String ip : map.keySet()) {
            if (map.get(ip) == maxCount) {
                result.add(ip);
            }
        }

        //Step 4: Sort and join
        Collections.sort(result);
        return String.join(",", result);

    }

}
