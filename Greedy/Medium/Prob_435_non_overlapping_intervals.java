package Greedy.Medium;

import java.util.Arrays;

public class Prob_435_non_overlapping_intervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int end = intervals[0][1];
        int count = 0;

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= end) {
                end = intervals[i][1];
            } else {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Prob_435_non_overlapping_intervals obj = new Prob_435_non_overlapping_intervals();

        int[][] intervals = {
                { 1, 2 },
                { 2, 3 },
                { 3, 4 },
                { 1, 3 }
        };

        int ans = obj.eraseOverlapIntervals(intervals);

        System.out.println(ans);
    }
}
