import java.util.Scanner;

public class Exercise03_17{
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        System.out.print("Scissor (0), Rock (1), Paper (2): ");
        int number=in.nextInt();
        
        int randomSCP=(int)(Math.random()*2+1);
        System.out.println(randomSCP);


    }
}