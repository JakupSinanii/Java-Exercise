package Chapter02;

import java.util.Scanner;

public class Exercise02_07 {
    public static void main(String[] args) {

        /*
         *
         * *2.7 (Find the number of years) Write a program that prompts the user to enter the minutes (e.g., 1 billion), and displays the maximum number of years and remaining days for the minutes. For simplicity, assume that a year has  days.
         *
         * */
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of minutes: ");
        long minutes = in.nextInt();

        int minutesInHours = 60;
        int minutesInDays = 24 * minutesInHours; // 1440
        int daysInyears = 365;

        long days = minutes / minutesInDays; //1000000000 / 1440 = 694,444.44444444444444444444444444

        long yearsFromMinute = days / daysInyears;  //694,444 / 365 = 1902.586

        long remainingDays = days % daysInyears; // 694,444 % 365 = 214

        System.out.print(minutes + " minutes is approximately " + yearsFromMinute + " years and " + remainingDays + " days remaining");


    }
}
