import java.util.Scanner;

public class Exercise03_03 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter a, b, c, d, e, f: ");
        double a = in.nextDouble();
        double b = in.nextDouble();
        double c = in.nextDouble();
        double d = in.nextDouble();
        double e = in.nextDouble();
        double f = in.nextDouble();

        double x = 0;
        double y = 0;
        double D = (a * d) - (b * c);
        if (d == 0) {
            System.out.print("The equation has no solution! ");
        } else {
            double Dx = (e * d) - (b * f);
            double Dy = (a * f) - (e * c);
            x = Dx / D;
            y = Dy / D;
            System.out.print("\nX is " + x + " Y is " + y+"\n\n");
        }

    }

}
