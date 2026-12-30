package practice_questions;

public class Factorial {
    
    public static int factorial (int n) {
        int result = 1;  

        if (n < 0 || n > 12) {
            throw new IllegalArgumentException("Choose a number from 0 to 12");
        }

        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result; 
    }
    public static void main(String[] args) {
        System.out.print(factorial(5)); 
    }
}