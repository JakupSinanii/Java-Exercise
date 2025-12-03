import java.util.Scanner;

public class Exercise03_11 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter a month in the year(e.g., 1 For Jan): ");
        int month=in.nextInt();
        System.out.print("Enter a year: ");
        int year=in.nextInt();

        if (year%4==0&&year%100!=0) {
            switch (month) {
                case 1:
                    System.out.println("January "+year+" has 31 days!");
                    break;
                case 2:
                    System.out.println("February "+year+" has 29 days!");
                    break;
                case 3:
                    System.out.println("March "+year+" has 31 days!");
                    break;
                case 4:
                    System.out.println("April "+year+" has 30 days!");
                    break;
                case 5:
                    System.out.println("May "+year+" has 31 days!");
                    break;
                case 6:
                    System.out.println("Jun "+year+" has 30 days!");
                    break;
                case 7:
                    System.out.println("July "+year+" has 31 days!");
                    break;
                case 8:
                    System.out.println("August "+year+" has 31 days!");
                    break;
                case 9:
                    System.out.println("September "+year+" has 30 days!");
                    break;
                case 10:
                    System.out.println("Octomber "+year+" has 31 days!");
                    break;
                default:
                    break;
            }}else{
                switch (month) {
                case 1:
                    System.out.println("January "+year+" has 31 days!");
                    break;
                case 2:
                    System.out.println("February "+year+" has 28 days!");
                    break;
                case 3:
                    System.out.println("March "+year+" has 31 days!");
                    break;
                case 4:
                    System.out.println("April "+year+" has 30 days!");
                    break;
                case 5:
                    System.out.println("May "+year+" has 31 days!");
                    break;
                case 6:
                    System.out.println("Jun "+year+" has 30 days!");
                    break;
                case 7:
                    System.out.println("July "+year+" has 31 days!");
                    break;
                case 8:
                    System.out.println("August "+year+" has 31 days!");
                    break;
                case 9:
                    System.out.println("September "+year+" has 30 days!");
                    break;
                case 10:
                    System.out.println("Octomber "+year+" has 31 days!");
                    break;
                default:
                    
                    break;
            }
        }

    }
}
