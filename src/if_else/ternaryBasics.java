package if_else;
import java.util.Scanner;
public class ternaryBasics {
    static void main(String[] args) {
        Scanner sb = new Scanner(System.in);
        System.out.println("Enter Number:");
        int n = sb.nextInt();
        System.out.println((n%2==0) ? "Eeven" :"odd");

    }
}
