package Greedy.Medium;

import java.util.Arrays;

public class Prob_2406_divide_intervals_into_minimum_number_of_groups {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;

        int[] start = new int[n];
        int[] end = new int[n];

        for(int i=0; i<n; i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);
        int i=0; int j=0; int count = 0;
        int max = 0;

        while(i < intervals.length){
            if(start[i] <= end[j]){
                count++;
                max = Math.max(count, max);
                i++;
            }else{
                count--;
                j++;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Prob_2406_divide_intervals_into_minimum_number_of_groups obj = new Prob_2406_divide_intervals_into_minimum_number_of_groups();
        int[][] intervals = {{5,10},{6,8},{1,5},{2,3},{1,10}};
        System.out.println(obj.minGroups(intervals));
    }
}
