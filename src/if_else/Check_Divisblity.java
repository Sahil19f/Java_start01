package if_else;
import java.util.Scanner;

public class Check_Divisblity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer:");
        int n = sc.nextInt();
        if (n%5 == 0 || n%3 == 0)
          System.out.println("Divisble by 5 or 3");
          else
              System.out.println("Not divisble by 5 or 3");
    }
}
