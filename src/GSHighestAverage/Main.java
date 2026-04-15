package GSHighestAverage;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String[][] arr = {
                {"Bob","87"}, {"Mike","35"},{"Bob","52"},
                {"Jason","35"}, {"Mike","55"}, {"Jessica","99"}
        };
        System.out.println(highestAverage(arr));
        System.out.println(highestAverageBruteForce(arr));
    }

    //Optimized Solution (HashMap)
    //Use a hashmap to store: key-> student name, value -> [sum, count]
    //Time Complexity: O(n) since each for loop runs n times
    //Space Complexity: O(n) since hashmap stores one entry per unique student, in worst case (all names different): n students -> n entries
    public static int highestAverage(String[][] arr) {

        Map<String, int[]> map = new HashMap<>();

        //Step 1: Build sum + count
        for (String[] entry : arr) {
            String student = entry[0];
            int score = Integer.parseInt(entry[1]);

            map.putIfAbsent(student, new int[2]);
            map.get(student)[0] += score;        //sum
            map.get(student)[1]++;              //count
        }

        //Step 2: Find max average
        int maxAvg = Integer.MIN_VALUE;

        for (int[] val : map.values()) {
            int avg = val[0] / val[1];
            maxAvg = Math.max(maxAvg, avg);
        }
        return maxAvg;

    }

    //Brute Force Solution
    //For every student, loop again through the array to collect all their scores.
    //Time Complexity: O(n^2), outer loop runs n times for each student array, inner loop runs n times to recompute student's scores
    //Space Complexity: O(1) since you only use a few variables and no extra data structures
    public static int highestAverageBruteForce(String[][] arr) {

        int maxAvg = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            String student = arr[i][0];

            int sum = 0;
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j][0].equals(student)) {
                    sum += Integer.parseInt(arr[j][1]);
                    count++;
                }
            }

            int avg = sum / count; // integer division = floor
            maxAvg = Math.max(maxAvg, avg);

        }

        return maxAvg;

    }

}
