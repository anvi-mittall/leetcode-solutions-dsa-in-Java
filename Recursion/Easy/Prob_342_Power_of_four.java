package Recursion.Easy;

public class Prob_342_Power_of_four {
    public boolean isPowerOfFour(int n) {
        if(n <= 0){
            return false;
        }
        if(n == 1){
            return true;
        }
        if(n % 4 != 0){
            return false;
        }
        return isPowerOfFour(n/4);
    }

    public static void main(String[] args) {
        Prob_342_Power_of_four solution = new Prob_342_Power_of_four();
        int n = 16; // Example input
        boolean result = solution.isPowerOfFour(n);
        
        System.out.println(n + " is a power of four: " + result);
    }
}
