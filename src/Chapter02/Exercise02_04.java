package Chapter02;

import java.util.Scanner;

public class Exercise02_04 {
    public static void main(String[] args) {

        /*
         *
         * 2.4 (Convert pounds into kilograms) Write a program that converts pounds into kilograms. The program prompts the user to enter a number in pounds, converts it to kilograms, and displays the result. One pound is  kilogram. 
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number in pounds: ");
        double pounds = in.nextDouble();

        double poundsToKilograms = pounds * 0.45359237;

        System.out.println(pounds + " pounds is " + poundsToKilograms + " kilograms");

    }
}
