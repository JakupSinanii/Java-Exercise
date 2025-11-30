package Chapter02;

import java.util.Scanner;

public class Exercise02_08 {
    public static void main(String[] args) {

        /*
         *
         * *2.8 (Current time) LiveExample 2.7, ShowCurrentTime.java, gives a program that displays the current time in GMT. Revise the program so that it prompts the user to enter the time zone in hours away from (offset to) GMT and displays the time in the specified time zone.
         *
         * */

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the time zone offset to GMT: ");
        int offset = in.nextInt();

        // Obtain the total miliseconds since midnight, Jan 1, 1970
        long totalMilliseconds = System.currentTimeMillis();

        // Obtain the total seconds since midnight, Jan 1, 1970
        long totalSeconds = totalMilliseconds / 1000;

        // Compute the current second in the minute in the hour
        long currentSecond = totalMilliseconds % 60;   // current second

        // Obtain the total minutes
        long totalMinutes = totalSeconds / 60; // total minutes

        // Obtain the current minute in the hour
        long currentMinute = totalMinutes % 60;    // current minute

        // Obtain the total hours
        long totalHours = totalMinutes / 60;    // totalHours

        // compute the current hour
        long currentHour = totalHours % 24 + offset;
        long currentHourWithGMT = currentHour + offset;
        System.out.print("Current Time is : " + currentHour + " : " + currentMinute + " : " + currentSecond);


    }
}
