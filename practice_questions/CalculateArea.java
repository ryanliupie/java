package practice_questions;

public class CalculateArea { // this is the the class and the things below are methods. 
    /**
     * Calculates the area of a rectangle.
     *
     * @param length the length of the rectangle
     * @param width the width of the rectangle
     * @return the area of the rectangle
     */

    public static double calculateArea(double length, double width) { 
        double area = length * width; 
        return area;  
}

    public static void main(String[] args) {
        System.out.print(calculateArea(5.0, 3.0)); 
    }
}