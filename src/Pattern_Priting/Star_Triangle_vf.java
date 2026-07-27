package Pattern_Priting;

import java.util.Scanner;

//method 1

public class Star_Triangle_vf {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
//      for (int i = 1; i <=n ; i++) {
//          for (int j = 1; j <=n ; j++) {
//              if((i+j)>n) System.out.print("* ");
//              else System.out.print("  ");

//          }
//          System.out.println();
//  }

// Method 2
      for (int i = 0; i <=n ; i++) { // Lines
          for (int j = 1; j <=n-i ; j++) { // spaces
               System.out.print("# "); //hashes
          }
          for (int j = 1; j <=i ; j++) { //stars
              System.out.print("* ");
          }
          System.out.println();
      }

  }
}

