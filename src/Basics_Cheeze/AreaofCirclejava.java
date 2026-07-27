package Basics_Cheeze;

import java.util.Scanner;

public class   AreaofCirclejava {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in); // inputs lene ke liye

       System.out.print("Enter Radius: ");
       double radius = sc.nextDouble();
      double volume = 3.141592 *radius*radius;
       System.out.println("area is: ");
       System.out.println(volume);

   }

}

