package MergeIntervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(merge(intervals)));
    }

    //Sort intervals by start, start with first interval, for each next interval: if overlap -> merge, else -> add to result
    //Time Complexity: O(nlogn) due to sorting
    //Space Complexity: O(n) since in the worst case, no intervals overlap -> result stores all n intervals -> O(n)
    public static int[][] merge(int[][] intervals) {

        if (intervals.length == 0) {
            return new int[0][0];
        }

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();
        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                //overlap -> merge
                current[1] = Math.max(current[1], intervals[i][1]);
            }
            else {
                result.add(current);
                current = intervals[i];
            }
        }

        result.add(current);

        return result.toArray(new int[result.size()][]);

    }

}
