package if_else;
import java.util.Scanner;
public class ternaryInVariable {
    static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.println("Enter Number :");
        int n = ab.nextInt();
        int ravi = (n>=0) ? 100:0;
        System.out.println(ravi);

    }
}
