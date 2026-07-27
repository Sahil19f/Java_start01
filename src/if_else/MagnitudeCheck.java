package if_else;
import java.util.Scanner;

public class MagnitudeCheck {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer");
        int m= sc.nextInt();
        if(m<69 )
            System.out.println("Magnitude is smaller than 69");
        else System.out.print("Magnitude is not smaller than 69");
    }
}
