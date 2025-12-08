package Chapter02;

import java.util.Scanner;

public class Exercise02_17 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the temperature in Fahrenheit between -58F and 41F: ");
        double temperatureInFahrenheit=in.nextDouble();
        
        System.out.print("Enter the wind speed miles per hour (must be greater han or equal to 2): ");
        double windSpeedPerMile=in.nextDouble();

        // the formula is
        if ((temperatureInFahrenheit>=-58&&temperatureInFahrenheit<=41)&&(windSpeedPerMile>=2)) {
            double formula=35.74+0.6215*temperatureInFahrenheit-35.75*Math.pow(windSpeedPerMile,0.16)+0.4275*temperatureInFahrenheit*Math.pow(windSpeedPerMile,0.16);
            System.out.print("The winf chill index is: "+formula);
        }else{
            System.out.println("The temp or wind speed need to be correct!!!");
        }
    }
    
}
