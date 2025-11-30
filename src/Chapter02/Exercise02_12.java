package Chapter02;

import java.util.Scanner;

public class Exercise02_12 {
    public static void main(String[] args) {

        /*
         *
         * 2.12 (Physics: finding runway length) Given an airplane’s acceleration a and take-off speed v, you can compute the minimum runway length needed for an airplane to take off using the following formula:
         * length = v(pow2)/2*a
         *2.12 (Physics: finding runway length) Given an airplane’s acceleration a and take-off speed v, you can compute the minimum runway length needed for an airplane to take off using the following formula:
         *
         * */

        Scanner in = new Scanner(System.in);

        System.out.print("Enter speed v: ");
        double v = in.nextDouble();

        System.out.print("Enter acceleration a: ");
        double a = in.nextDouble();

        double length = Math.pow(v, 2) / (2 * a);

        System.out.print("The minimum runway for this airplane is " + length + " meters");
    }
}
