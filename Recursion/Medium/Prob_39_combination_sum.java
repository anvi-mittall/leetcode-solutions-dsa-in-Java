package Recursion.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_39_combination_sum {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        findCombination(0,0,target, new ArrayList<>(), candidates);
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
        findCombination(index, sum + candidates[index], target, list, candidates);

        //backtrack
        list.remove(list.size() - 1);
        findCombination(index + 1, sum, target, list, candidates);
    }

    public static void main(String[] args) {
        Prob_39_combination_sum solution = new Prob_39_combination_sum();
        int[] candidates = {2, 3, 6, 7}; // Example input
        int target = 7; // Example target
        List<List<Integer>> result = solution.combinationSum(candidates, target);
        
        System.out.println("Combinations that sum to " + target + ": " + result);
    }
}
