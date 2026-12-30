package practice_questions;

public class SumEven {


    public static int sumEvenNumbers(int n) {
        int counter = 0; 

        for (int i = 0; i <= n; i += 2) {
            counter+=i; 
        }
        return counter; 
    }
    public static void main(String[] args) {
        System.out.println(sumEvenNumbers(10)); 
    }   
}