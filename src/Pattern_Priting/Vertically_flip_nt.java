package Pattern_Priting;
import java.util.Scanner;

public class Vertically_flip_nt {

    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

// Method 2
        for (int i = 0; i <=n ; i++) { // Lines
            for (int j = 1; j <=n-i ; j++) { // spaces
                System.out.print(" " +" "); //hashes
            }
            for (int j = 1; j <=i ; j++) { //stars
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
}


