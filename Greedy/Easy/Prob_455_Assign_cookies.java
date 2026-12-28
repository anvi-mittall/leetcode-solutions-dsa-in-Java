package Greedy.Easy;

import java.util.Arrays;

public class Prob_455_Assign_cookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i = 0;
        int j = 0;
        int count = 0;
        
        while(i < g.length && j < s.length){
            if(s[j] >= g[i]){
                i++;
                j++;
                count++;
            }else{
                j++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Prob_455_Assign_cookies obj = new Prob_455_Assign_cookies();
        int[] g = {1, 2, 3};
        int[] s = {1, 1};
        System.out.println(obj.findContentChildren(g, s)); // Output: 1
    }
}
