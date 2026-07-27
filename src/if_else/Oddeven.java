package if_else;
import java.util.Scanner;

public class Oddeven {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.print("Enter Number:");
        int n = sa.nextInt();
        if (n % 2 == 0)
            System.out.println("Even Number");

        else {
            System.out.println("Odd Number");
            System.out.println("Arpit hates Shravan");

        }
    }
}