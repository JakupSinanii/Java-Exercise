package Chapter02;

import java.util.Scanner;

public class Exercise02_11 {
    public static void main(String[] args) {

        /*
         *
         * 2.11 (Population projection) Rewrite Programming Exercise 1.11 to prompt the user to enter the number of years and display the population after the number of years. Use the hint in Programming Exercise 1.11 for this program. Here is a sample run of the program: 
         *
         * */
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of years: ");
        int years = in.nextInt();
        long initialPopulation = 312032486;

        long secondsInYears = 60 * 60 * 24 * 365;

        long bornPerYear = secondsInYears / 7;
        long deathPerYear = secondsInYears / 13;
        long migrantsPerYear = secondsInYears / 45;

        long netChangePerYear = bornPerYear - deathPerYear + migrantsPerYear;

        long populationAfterYears = (long) years * netChangePerYear + initialPopulation;

        System.out.print("The population in " + years + " is " + populationAfterYears);


    }
}
