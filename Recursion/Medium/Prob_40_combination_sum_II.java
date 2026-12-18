package Recursion.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Prob_40_combination_sum_II {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        findCombination(0,0,target,new ArrayList<>(), candidates);
        return ans;
    }

    public void findCombination(int index, int sum, int target, List<Integer> list, int[] candidates){
        if(sum == target){
            ans.add(new ArrayList<>(list));
            return;
        }

        if(index == candidates.length || sum > target){
            return;
        }

        //pick
        list.add(candidates[index]);
        findCombination(index + 1, sum + candidates[index], target, list, candidates);

        //backtrack
        list.remove(list.size() - 1);

        // Not Pick - skip duplicates
        int next = index + 1;
        while(next < candidates.length && candidates[next] == candidates[index]){
            next++;
        }

        findCombination(next, sum, target, list, candidates);
    }

    public static void main(String[] args) {
        Prob_40_combination_sum_II solution = new Prob_40_combination_sum_II();
        int[] candidates = {10,1,2,7,6,1,5}; // Example input
        int target = 8; // Example target
        List<List<Integer>> result = solution.combinationSum2(candidates, target);
        
        System.out.println("Unique combinations that sum to " + target + ": " + result);
    }
}
