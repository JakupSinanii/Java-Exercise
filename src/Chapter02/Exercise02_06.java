package Chapter02;

import java.util.Scanner;

public class Exercise02_06 {
    public static void main(String[] args) {

        /*
         *
         * **2.6 (Sum the digits in an integer) Write a program that reads an integer between  and  and adds all the digits in the integer. For example, if an integer is , the sum of all its digits is . Hint: Use the  operator to extract digits, and use the  operator to remove the extracted digit. For instance,  and . Here is a sample run:   
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.println("Enter an integer between 0 and 1000: ");
        int n = in.nextInt();
        int d = n;
        int sum = 0;

        int remainingDigits = d % 10;
        sum += remainingDigits;

        d = d / 10;

        remainingDigits = d % 10;
        sum += remainingDigits;

        d = d / 10;
        remainingDigits = d % 10;
        sum += remainingDigits;

        System.out.print("The sum of all digits in " + n + " is " + sum);
    }
}
