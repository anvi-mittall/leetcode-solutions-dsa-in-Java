package Recursion.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_78_subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        for(int num : nums){
            int n = outer.size();
            for(int i=0; i<n; i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }

    public static void main(String[] args) {
        Prob_78_subsets solution = new Prob_78_subsets();
        int[] nums = {1, 2, 3}; // Example input
        List<List<Integer>> result = solution.subsets(nums);
        
        System.out.println("All subsets: " + result);
    }
}
