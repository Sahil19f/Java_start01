package if_else;
import java.util.Scanner;
public class PointPosition {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x coordinate");
        int x = sc.nextInt();

        System.out.println("Enter y coordinate");
        int y  = sc.nextInt();

        if (x > 0 && y >0){
            System.out.println("Point Lies in 1st Quadrant");

        }
        else if (x < 0 && y > 0){
            System.out.println("Point Lies in 2nd Quadrant");

        }
        else if (x < 0 && y < 0){
            System.out.println("Point Lies in 3rd Quadrant");

        }
        else if  ( x > 0 && y < 0){
            System.out.println("Point Loes in 4th Quadrant");

        }
        else if (x == 0 && y ==0){
            System.out.println("Point Lies at the origin");
        }
        else if (x == 0){
            System.out.println("Point Lies on Y-axis");
        }
        else if (y == 0){
            System.out.println("Point Lies on X-axis");
        }

    }
}
