package Greedy.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_57_insert_interval {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();

        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            list.add(intervals[i]);
            i++;
        }

        while (i < intervals.length && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);

            i++;
        }
        list.add(newInterval);

        while (i < intervals.length) {
            list.add(intervals[i]);
            i++;
        }

        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {
        Prob_57_insert_interval obj = new Prob_57_insert_interval();

        int[][] intervals = {
                { 1, 3 },
                { 6, 9 }
        };

        int[] newInterval = { 2, 5 };

        int[][] ans = obj.insert(intervals, newInterval);

        for (int i = 0; i < ans.length; i++) {
            System.out.println(java.util.Arrays.toString(ans[i]));
        }
    }
}
