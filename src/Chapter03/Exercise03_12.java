import java.util.Scanner;

public class Exercise03_12 {
    public static void main(String[] args) {
        
        Scanner in =new Scanner(System.in);
        System.out.println("Enter a three-digit integer:  ");
        int threeDigit=in.nextInt();

        int firstNum=threeDigit/100;
        int lastNum=threeDigit%10;
        int midleNum=(threeDigit/10)%10;

        if ((threeDigit/100)==lastNum&&(threeDigit%10)==firstNum&&((threeDigit/10)%10)==midleNum) {
            System.out.println(threeDigit+" is palindrom!");
        }else{
            System.out.println(threeDigit+" is not a palindrom!");
        }

        System.out.println(firstNum+" "+midleNum+" "+lastNum);
    }
}
