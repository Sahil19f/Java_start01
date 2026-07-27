package Pattern_Priting;

import java.util.Scanner;

public class Printing_odd_Number_triangle {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 4; // number of rows
        for (int i = 1; i <=n ; i++) { // rows
            for (int j = 1; j <=i; j++) { // columns
                System.out.print((2 *j-1)+" ");


            }
            System.out.println();

        }

    }
}
