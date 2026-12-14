package Recursion.Easy;

public class Prob_1342_number_of_steps_to_reduce_a_number_to_zero {
    public int numberOfSteps(int num) {
        return helper(num, 0);
    }

    private int helper(int num, int steps){
        if(num == 0){
            return steps;
        }

        if(num % 2 == 0){
            return helper(num/2, steps + 1);
        }
        return helper(num - 1, steps + 1);
    }

    public static void main(String[] args) {
        Prob_1342_number_of_steps_to_reduce_a_number_to_zero solution = new Prob_1342_number_of_steps_to_reduce_a_number_to_zero();
        int num = 14; // Example input
        int result = solution.numberOfSteps(num);
        
        System.out.println("Number of steps to reduce " + num + " to zero: " + result);
    }
}
