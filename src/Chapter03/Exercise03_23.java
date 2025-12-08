package Chapter03;

import java.util.Scanner;

public class Exercise03_23 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a point with two cordinates: ");
        double x=in.nextDouble();
        double y = in.nextDouble();

        double distance = Math.pow(Math.pow(x, 2) + Math.pow(y, 2), 0.5);

        if ((x<=10/2)&&(y<=5.0/2)) {
            System.out.println("Point (" + x + ", " + y + ") is in the rectangle!");
        }
        else{
            System.out.println("Point (" + x + ", " + y + ") is not in the rectangle!");
        }
    }
    
}
