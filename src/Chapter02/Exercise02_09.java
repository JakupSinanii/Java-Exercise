package Chapter02;

import java.util.Scanner;

public class Exercise02_09 {
    public static void main(String[] args) {

        /*
         *
         * *2.9 (Physics: acceleration) Average acceleration is defined as the change of velocity divided by the time taken to make the change, as shown in the following formula:
         * a=v1-v0/t
         * *2.9 (Physics: acceleration) Average acceleration is defined as the change of velocity divided by the time taken to make the change, as shown in the following formula:
         * */

        Scanner in = new Scanner(System.in);
        System.out.print("Enter v0, v1, and t: ");
        double v0 = in.nextDouble();
        double v1 = in.nextDouble();
        double t = in.nextDouble();


        double a = (v1 - v0) / t;

        System.out.print("The average acceleration is " + a);
    }
}
