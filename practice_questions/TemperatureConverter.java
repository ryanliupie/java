package practice_questions;

public class TemperatureConverter {
    
    /* Converts a temperature from Celsius to Fahrenheit 
       Formula = C x 9/5 + 32
    */

    public static double convertTemperature(double celsius) { // in Java, dividing two integers produces an integer, so we must include the ".0"
        double f = celsius * (9.0/5.0) + 32;
        return f; 
    }
    public static void main(String[] args) {
        System.out.print(convertTemperature(5.4)); 
    }
}