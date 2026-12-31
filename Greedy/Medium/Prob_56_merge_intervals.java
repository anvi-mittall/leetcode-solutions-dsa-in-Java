package Greedy.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Prob_56_merge_intervals {
    public int[][] merge(int[][] intervals) {
        List<int[]> list = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int i = 0;

        while (i < intervals.length) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            while (i + 1 < intervals.length && end >= intervals[i + 1][0]) {
                end = Math.max(end, intervals[i + 1][1]);
                i++;
            }
            list.add(new int[] { start, end });
            i++;
        }
        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {
        Prob_56_merge_intervals obj = new Prob_56_merge_intervals();

        int[][] intervals = {
                { 1, 3 },
                { 2, 6 },
                { 8, 10 },
                { 15, 18 }
        };

        int[][] ans = obj.merge(intervals);

        for (int i = 0; i < ans.length; i++) {
            System.out.println(Arrays.toString(ans[i]));
        }
    }
}
