import java.util.Scanner;

public class Exercise03_19 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter three edges (length in double): ");
        double a=in.nextDouble();
        double b=in.nextDouble();
        double c=in.nextDouble();

        if (a+b>c&&a+c>b&&b+c>a) {
            System.out.println("The perimeter is "+(a+b+c));
        }else{
            System.out.println("Invalid perimeter!");
        }
    }
}
