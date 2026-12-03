package if_else;

import java.util.Scanner;

public class  IsInteger {
    static void main(String[] args) {
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        double n = sb.nextDouble(); // n = 3.1415
        int x = (int)n; // x = 3
        if(n-x > 0) System.out.println("Not an Integer");
        else System.out.println("Is an integer");

    }
}
