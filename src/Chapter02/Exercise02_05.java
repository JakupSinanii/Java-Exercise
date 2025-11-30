package Chapter02;

import java.util.Scanner;

public class Exercise02_05 {
    public static void main(String[] args) {

        /*
         *
         * 2.4 (Convert pounds into kilograms) Write a program that converts pounds into kilograms. The program prompts the user to enter a number in pounds, converts it to kilograms, and displays the result. One pound is  kilogram. 
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.print("Enter subtotal and gratuity rate: ");
        double subtotal = in.nextDouble();
        double gratuityRate = in.nextDouble() / 100;

        double gratuityIs = subtotal * gratuityRate;
        double totalIs = subtotal + gratuityIs;

        System.out.print("The gratuity is " + gratuityIs + " total is " + totalIs + "\n");


    }
}
