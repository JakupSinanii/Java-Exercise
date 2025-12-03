import java.util.Scanner;

public class Exercise03_08 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.println("Enter three integers: ");
        int number1=in.nextInt();
        int number2=in.nextInt();
        int number3=in.nextInt();

        int temp=0;
        
        if (number1>number2) {
            temp=number1;
            number1=number2;
            number2=temp;
        }
        
        if (number2>number3) {
            temp=number2;
            number2=number3;
            number3=temp;
        }

        if (number1>number2) {
            temp=number1;
            number1=number2;
            number2=temp;
        }

        System.out.println("The sorted numbers are: "+number1+" "+number2+" "+number3);

    }
}
