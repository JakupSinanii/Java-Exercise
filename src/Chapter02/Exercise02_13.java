package Chapter02;

import java.util.Scanner;

public class Exercise02_13 {
    public static void main(String[] args) {

        /*
         ***2.13 (Financial application: compound value) Suppose you save $100 each month into a savings account with an annual interest rate of 5%. Therefore, the monthly interest rate is 0.05/12=0.00417. After the first month, the value in the account becomes 100 * (1+0.00417)=100.417
         * After the second month, the value in the account becomes
         * (100+100.417)*(1+0.00417)=201.252
         * and so on
         * Write a program that prompts the user to enter a monthly saving amount and displays the account value after the sixth month. (In Programming Exercise 5.30, you will use a loop to simplify the code and display the account value for any month.)
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.print("Enter monthly saving amount: ");
        double monthlySavings = in.nextDouble();
        double monthlyInterestRate = 0.00417;

        double accountValueInFirstMonth = monthlySavings * (1 + monthlyInterestRate);
        System.out.print("\nAfter the first month, the account value is: " + accountValueInFirstMonth);

        double accountvalueInSecondMonth = (monthlySavings + accountValueInFirstMonth) * (1 + monthlyInterestRate);
        System.out.print("\nAfter the second month, the account value is: " + accountvalueInSecondMonth);

        double accountValueInThirdMonth = (monthlySavings + accountvalueInSecondMonth) * (1 + monthlyInterestRate);
        System.out.print("\nAfter the third month, the account value is: " + accountValueInThirdMonth);

        double accountValueInFourthMonth = (monthlySavings + accountValueInThirdMonth) * (1 + monthlyInterestRate);

        double accountValueInFifthMonth = (monthlySavings + accountValueInFourthMonth) * (1 + monthlyInterestRate);

        double accountValueInSixthMonth = (monthlySavings + accountValueInFifthMonth) * (1 + monthlyInterestRate);
        System.out.println("\nAfter the sixth month, the account value is: " + accountValueInSixthMonth);


    }
}
