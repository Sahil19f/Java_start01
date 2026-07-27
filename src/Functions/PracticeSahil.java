package Functions;

import java.util.Scanner;

public class PracticeSahil {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n;
      System.out.println("Enter the value of n");
      n = sc.nextInt();
      printName(n);


    }
    public static void printName(int n){
        for (int i = 1; i <=n ; i++) {
            System.out.println("Sahil");

        }
    }
}
