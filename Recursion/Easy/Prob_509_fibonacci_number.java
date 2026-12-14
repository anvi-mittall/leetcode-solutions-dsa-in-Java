package Recursion.Easy;

public class Prob_509_fibonacci_number {
    public int fib(int n) {
        if (n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        else{
            return fib(n-1) + fib(n-2);
        }
    }

    public static void main(String[] args) {
        Prob_509_fibonacci_number solution = new Prob_509_fibonacci_number();
        int n = 5; // Example input
        int result = solution.fib(n);
        
        System.out.println("The " + n + "th Fibonacci number is: " + result);
    }
}
