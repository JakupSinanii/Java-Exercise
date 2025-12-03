import java.util.Scanner;

public class Exercise03_06{
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter weight in pounds: ");
        double weightInPounds=in.nextDouble();

        System.out.print("Enter feet: ");
        double feet=in.nextDouble();

        System.out.print("Enter inches: ");
        double inches=in.nextDouble();

        double weightInKg=weightInPounds*0.453598;
        double totalInches=(feet*12)+inches;
        double heightInM=totalInches*0.0254;

        double BMI=weightInKg/(Math.pow(heightInM,2));
        
        System.out.print("BMI is "+BMI);
        if (BMI<18.5) {
            System.out.println(" Underweight");
        }else if (BMI <25) {
            System.out.println(" Normal");
        }else if (BMI < 30) {
            System.out.println(" Overweight");
        }else{
            System.out.println(" Obese");
        }
    }
}