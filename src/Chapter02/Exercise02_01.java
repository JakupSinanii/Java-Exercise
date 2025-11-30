package Chapter02;

import java.util.Scanner;

public class Exercise02_01 {
    public static void main(String[] args) {

        /*
         *
         * 2.1 (Convert Celsius to Fahrenheit) Write a program that reads a Celsius degree in a  value from the console, then converts it to Fahrenheit, and displays the result. The formula for the conversion is as follows: 
         *
         * */

        Scanner in = new Scanner(System.in);

        System.out.print("Enter a temperature in Celcius: ");
        double degreesInCelcius = in.nextDouble();

        double fahrenheit = (9.0 / 5) * degreesInCelcius + 32;
        System.out.println(degreesInCelcius + " Celcius is " + fahrenheit + " Fahrenheit");
    }
}
