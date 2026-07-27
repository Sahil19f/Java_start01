package Loops;
import java.util.Scanner;

public class basicloop {

    static void main(String[] args) {

        Scanner ab = new Scanner(System.in);
        System.out.println("take input from user:");
        int n = ab.nextInt();
        for(int i = 1; i<= n; i++){
            System.out.print(i+" ");
        }

    }
}
