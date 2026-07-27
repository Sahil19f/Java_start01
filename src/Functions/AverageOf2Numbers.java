package Functions;

import java.util.Scanner;

public class AverageOf2Numbers {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int n;



        double answer =  getAverage(5, 6);
   System.out.println("Average is  : "+ answer);
 }
 public static double getAverage(int a, int b){
     double avg =(double)(a+b)/2;
     return avg;
 }
 public static void printSum(int n){
     int sum = 0;
     for (int num = 1; num <=n ; num++) {
         sum = sum +num;

     }
     System.out.println("Sum is : " + sum);
 }

}






