package Recursion.Medium;

public class Prob_1922_count_good_numbers {
    static long MOD = 1000000007;

    public int countGoodNumbers(long n) {
        long even = (n + 1)/2;
        long odd = n/2;

        return (int)((power(5, even) * power(4, odd)) % MOD);
    }

    static long power(long a, long b){
        if(b == 0){
            return 1;
        }

        long half = power(a, b/2);

        if(b % 2 == 0){
            return (half * half) % MOD;
        }
        return (a * half % MOD * half) % MOD;
    }

    public static void main(String[] args) {
        Prob_1922_count_good_numbers solution = new Prob_1922_count_good_numbers();
        long n = 50; // Example input
        int result = solution.countGoodNumbers(n);
        
        System.out.println("Count of good numbers: " + result);
    }
}
