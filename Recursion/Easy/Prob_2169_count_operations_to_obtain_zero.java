package Recursion.Easy;

public class Prob_2169_count_operations_to_obtain_zero {
    public int countOperations(int num1, int num2) {
        return helper(num1, num2, 0);
    }

    private int helper(int num1, int num2, int oper){
        if(num1 == 0 || num2 == 0){
            return oper;
        }

        if(num1 >= num2){
            return helper(num1-num2, num2, oper+1);
        }
        return helper(num1, num2-num1, oper+1);
    }

    public static void main(String[] args) {
        Prob_2169_count_operations_to_obtain_zero solution = new Prob_2169_count_operations_to_obtain_zero();
        int num1 = 2; // Example input
        int num2 = 3; // Example input
        int result = solution.countOperations(num1, num2);
        
        System.out.println("Number of operations to obtain zero from " + num1 + " and " + num2 + ": " + result);
    }
}
