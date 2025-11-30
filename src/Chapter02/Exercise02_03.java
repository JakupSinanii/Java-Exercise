package Chapter02;

import java.util.Scanner;

public class Exercise02_03 {
    public static void main(String[] args) {


        /*
         *
         * 2.3 (Convert feet into meters) Write a program that reads a number in feet, converts it to meters, and displays the result. One foot is  meter. 
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.print("Enter a value for feet: ");

        double feet = in.nextDouble();
        double feetForMeters = feet * 0.305;

        System.out.println(feet + " feet is " + feetForMeters + " meters");
    }
}
