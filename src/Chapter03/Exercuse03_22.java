package Chapter03;

import java.util.Scanner;

public class Exercuse03_22 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter a point which two cordinats: ");
        double x = in.nextDouble();
        double y = in.nextDouble();

        double distance = Math.pow(Math.pow(x, 2) + Math.pow(y, 2), 0.5);

        if (distance > 10) {
            System.out.println("Point (" + x + ", " + y + ") is not in the circle!");

        } else {

            System.out.println("Point (" + x + ", " + y + ") is in the circle!");
        }

    }
}
