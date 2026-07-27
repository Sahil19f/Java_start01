package Array;

import java.util.Scanner;

public class practice {
   public static void main(String[] args) {
       int size;
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of array:");
       size = sc.nextInt();

       int arr[] = new int[size];
       for (int i = 1; i <size ; i++) {
           int index = i-1;
           System.out.println("Enter the value of index:" +index);
           arr[index] = sc.nextInt();

       }
       int sum = 0;
       for(int num:arr){
           sum =sum+num;
       }
       System.out.println("Total Sum:"+sum);
    }
}
