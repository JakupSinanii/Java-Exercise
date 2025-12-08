import java.util.Scanner;

public class Exercise03_18 {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter package weight: ");
        double packageWeight=in.nextDouble();

        if (packageWeight>0&&packageWeight<=1) {
            System.out.println("The shipping cost is $3.5");
        }else if (packageWeight>1&&packageWeight<=3) {
            System.out.println("The shipping cost is $5.5");
        }else if (packageWeight>3&&packageWeight<=10) {
            System.out.println("The shipping cost is $8.5");
        }else if (packageWeight>10&&packageWeight<=20) {
            System.out.println("The shipping cost is $10.5");
        }else{
            System.out.println("The package cannot be shipped.");
        }
    }
}
