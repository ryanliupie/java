package practice_questions;

public class EvenOrOdd {
    /* Determines whether an integer is even or odd */

    public static boolean isEven (int number) { 

        if (number % 2 == 0) { 
            return true; 
        }
        else {
            return false; 
        }   
    }
    public static void main(String[] args) {
        System.out.print(isEven(2));        
    }
}
