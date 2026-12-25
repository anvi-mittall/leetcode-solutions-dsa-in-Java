package Recursion.Medium;

import java.util.ArrayList;
import java.util.List;

public class Prob_17_letter_combinations_of_a_phone_number {
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0){
            return new ArrayList<>();
        }
        return padRet("", digits);
    }

    static ArrayList<String> padRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        int digit = up.charAt(0) - '0';

        String[] mapping = { "", "" , "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        String letters = mapping[digit];

        ArrayList<String> list = new ArrayList<>();

        for(int i=0; i<letters.length(); i++){
            char ch = letters.charAt(i);
            list.addAll(padRet(p + ch, up.substring(1)));
        }
        return list;
    }

    public static void main(String[] args) {
        Prob_17_letter_combinations_of_a_phone_number solution = new Prob_17_letter_combinations_of_a_phone_number();
        String digits = "23";
        List<String> combinations = solution.letterCombinations(digits);
        System.out.println(combinations);
    }
}
