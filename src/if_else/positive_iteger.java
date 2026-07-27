package if_else;
import java.util.Scanner;
public class positive_iteger {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer:");
        int num = sc.nextInt();
        if (num % 5 == 0){
            System.out.println("The Number is divisble byt 5");
        } else{
            System.out.println("The integer is not divisble by 5");
        }

    }
}
