package Bit_Manipulation.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_78_subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        for(int i=0; i<(1<<n); i++){
            List<Integer> list = new ArrayList<>();
            for(int j=0; j<n; j++){
                if((i & (1<<j)) != 0){
                    list.add(nums[j]);
                }
            }
            ans.add(list);
        }
        return ans;
    }

    public static void main(String[] args) {
        Prob_78_subsets solution = new Prob_78_subsets();
        int[] nums = {1, 2, 3}; // Example input
        List<List<Integer>> result = solution.subsets(nums);
        
        System.out.println("The subsets are: " + result);
    }
}
