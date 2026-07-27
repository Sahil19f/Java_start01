package Pattern_Priting;

import java.util.Scanner;

public class StarTriangleHorFlipped {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt() ;
      int a = n; // no of stars to be printed in each line
      for (int i = 1; i <=n ; i++) {
          for (int j = 1; j <=n+1-i ; j++) {
             System.out.print("*"+" ");
             // System.out.print(j+" ");
              //System.out.print((char)(j+96)+" "); //
          }
          a--;
          System.out.println();

      }


    }
}
