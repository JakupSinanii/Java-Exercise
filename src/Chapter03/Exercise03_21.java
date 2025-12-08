package Chapter03;

import java.util.Scanner;

public class Exercise03_21 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a year: (e.g., 2000): ");
        int year = in.nextInt();

        System.out.print("Enter a month: 1-12: ");
        int month = in.nextInt();

        System.out.print("Enter the day of the month: 1-31: ");
        int day = in.nextInt();

        // k is the year of the century
        int k = year % 100;

        int j = year / 100;

        int h = (day + (26 * (month + 1)) / 10 + k + (k / 4) + (j / 4) + 5 * j) % 7;

        switch (h) {
            case 0:
                System.out.print("Day of the week is Saturday\n");
                break;
            case 1:
                System.out.print("Day of the week is Sunday\n");
                break;
            case 2:
                System.out.print("Day of the week is Monday\n");
                break;
            case 3:
                System.out.print("Day of the week is Tuesday\n");
                break;
            case 4:
                System.out.print("Day of the week is Wednesday\n");
                break;
            case 5:
                System.out.print("Day of the week is Thursday\n");
                break;
            case 6:
                System.out.print("Day of the week is Friday\n");
                break;
        }

        

    }

}
