package Pattern_Priting;


import java.util.Scanner;

public class Alphabet_triangle_vf {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
        int s = 4;
        for (int i = 0; i <n; i++) {
            // Print leading spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");


            }
            // Char print
            for (int j = 0; j <=i ; j++) {
                System.out.print((char)(65+i) + " ");

            }
            System.out.println();

        }

    }
}
