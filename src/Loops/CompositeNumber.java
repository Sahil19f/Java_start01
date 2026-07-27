package Loops;
import java.sql.SQLOutput;
import java.util.Scanner;

public class CompositeNumber {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number:");
        int n = sc.nextInt();
        boolean flag = true; // true means prime
        for (int i = 2; i<=Math.sqrt(n) ; i++) {
            if(n%i ==0){ // 'i' to n ek factor 'nikla'
                System.out.println("Composite Number");
                flag = false ; //1 mean composite
                break;
            }

        }
        if(n==1) System.out.println("Neither Prime nor Composite ");
        else if(flag=false) System.out.println("Composite Number");
        else System.out.println("Prime Number");

        }


    }

