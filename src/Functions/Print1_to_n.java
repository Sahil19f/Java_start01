package Functions;

import java.util.Scanner;

public class Print1_to_n {
 public   static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the value of n");
     int n = sc.nextInt();
     printSum(n);
     
    }
    public static void printSum(int n){
     int sum =0;
        for (int num = 1; num <n ; num++) {
            sum = sum+num;
            
        }
        System.out.println("Priting Sum: "+ sum);
        
    }
    public static void printName(int n){
        for (int i = 1; i < n; i++) {
            System.out.println("Sahil");
            
        }
    }
}
