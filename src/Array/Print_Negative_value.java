package Array;

import java.util.Scanner;

public class Print_Negative_value {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
      System.out.println("Enter Array Elements: ");
      for (int i = 0; i <n ; i++)
          arr[i] = sc.nextInt();

      //Printing Negative values

      for (int i = 0; i <n ; i++) {
          if(arr[i]<0) System.out.print(arr[i]+" ");

      }



      }
}

