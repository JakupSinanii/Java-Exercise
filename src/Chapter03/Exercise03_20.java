import java.util.Scanner;

public class Exercise03_20 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the temperature in Fahrenheit between -58F and 41F: ");
        double temperatureInFahrenheit=in.nextDouble();
        
        System.out.print("Enter the wind speed miles per hour (must be greater han or equal to 2): ");
        double windSpeedPerMile=in.nextDouble();

        // the formula is
       if (!(temperatureInFahrenheit>=-58&&temperatureInFahrenheit<=41)) {
        System.out.println("Temperature must be between -58F and 41F");
       }else if (!(windSpeedPerMile>=2)) {
        System.out.println("Speed must be greater than or equal to 2");
       }else{
        double formula=35.74+0.6215*temperatureInFahrenheit-35.75*Math.pow(windSpeedPerMile,0.16)+0.4275*temperatureInFahrenheit*Math.pow(windSpeedPerMile,0.16);
            System.out.print("The winf chill index is: "+formula);
       }

    }
    
}
