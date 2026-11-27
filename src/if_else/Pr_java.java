package if_else;

import java.util.Scanner;

public class Pr_java {
 public   static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println(" Enter the marks: ");
     int marks = sc.nextInt();
     if(marks<=25){
         System.out.println("it prints fail grade:");
     }
     else System.out.println("it prints pass grade");



    }
}
