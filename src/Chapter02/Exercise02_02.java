package Chapter02;

import java.util.Scanner;

public class Exercise02_02 {
    public static void main(String[] args) {

        /*
         *
         * 2.2 (Compute the volume of a cylinder) Write a program that reads in the radius and length of a cylinder and computes the area and volume using the following formulas:
         *
         * */
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the radius length of a cylinder: ");

        double radius = in.nextDouble();
        double length = in.nextDouble();

        double area = radius * radius * Math.PI;
        double volume = area * length;

        System.out.print("The area is: " + area);
        System.out.print("\nThe volume of cylinder is: " + volume);
    }
}
