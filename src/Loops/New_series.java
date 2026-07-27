package Loops;
import java.util.Scanner ;

public class New_series {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 99; i <=4*n-95; i--) {
            System.out.print(i+" ");


        }
    }
}
