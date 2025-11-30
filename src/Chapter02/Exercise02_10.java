package Chapter02;

import java.util.Scanner;

public class Exercise02_10 {
    public static void main(String[] args) {

        /*
         *
         * 2.10 (Science: calculating energy) Write a program that calculates the energy needed to heat water from an initial temperature to a final temperature. Your program should prompt the user to enter the amount of water in kilograms and the initial and final temperatures of the water. The formula to compute the energy is 
         *
         *  */

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the amount of water in KG: ");
        double M = in.nextDouble();

        System.out.print("Enter the Initial temperature: ");
        double initialTemperature = in.nextDouble();

        System.out.print("Enter the final temperature: ");
        double finalTemperature = in.nextDouble();

        double Q = M * (finalTemperature - initialTemperature) * 4184;

        System.out.print("The energy needed is: " + Q);


    }
}
