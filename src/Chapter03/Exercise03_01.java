import java.util.Scanner;

public class Exercise03_01{
    public static void main(String[]args){

        /*
        
        */
       Scanner in =new Scanner(System.in);
       System.out.print("Enter a, b, c: ");
       double a=in.nextDouble();
       double b=in.nextDouble();
       double c=in.nextDouble();
               double discriminant = (-b + Math.pow((Math.pow(b, 2) - 4 * a * c), 0.5)) / (2 * a);
       System.out.print(discriminant);
       System.out.println("The equation has two roots "+discriminant);
    }
}