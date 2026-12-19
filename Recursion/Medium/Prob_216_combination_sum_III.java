package Recursion.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_216_combination_sum_III {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        findCombination(1, 0, k, n, new ArrayList<>());
        return ans;
    }

    public void findCombination(int start, int sum, int k, int n, List<Integer> list){
        if(list.size() == k){
            if(sum == n){
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        for(int i=start; i<=9; i++){
            list.add(i);
            findCombination(i + 1, sum + i, k, n, list);
            list.remove(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        Prob_216_combination_sum_III solution = new Prob_216_combination_sum_III();
        int k = 3; // Example input for number of elements
        int n = 7; // Example target sum
        List<List<Integer>> result = solution.combinationSum3(k, n);
        
        System.out.println("Unique combinations of " + k + " numbers that sum to " + n + ": " + result);
    }
}
