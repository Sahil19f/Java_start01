package if_else;
import java.sql.SQLOutput;
import java.util.Scanner;

public class SidesofAntriangle  {
    public static void main(String[] args){
        Scanner sb = new Scanner (System.in);
        System.out.println("Enter 1st Side:");
        int a = sb.nextInt();
        System.out.println("Enter 2nd Side:");
        int b = sb.nextInt();
        System.out.println("Enter 3rd Side:");
        int c = sb.nextInt();
        if(a+b>c && b+c>a && c+a>b)
        System.out.println("Valid Trianle");
        else System.out.println("Invalid Trianle");

    }
}
