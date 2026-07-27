package if_else;
import java.util.Scanner;

public class GreatestofThree {
    static void main(String[] args) {
        Scanner sb =new Scanner(System.in);
        System.out.print("Enter 1st no: ");
        int a = sb.nextInt();
        System.out.print("Enter 2nd no :");
        int b = sb.nextInt();
        System.out.print("Enter 3rd no:");
        int c = sb.nextInt();

        if(a>b && a>c) System.out.println(a);
    }
}
