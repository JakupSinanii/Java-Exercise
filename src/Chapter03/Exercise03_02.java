import java.util.Scanner;

public class Exercise03_02{
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        int number1=(int)(Math.random()*999);
        int number2=(int)(Math.random()*999);
        System.out.println(number1);
        System.out.println(number2);
        int sum=number1+number2;
        System.out.println(sum);
        
    }
}