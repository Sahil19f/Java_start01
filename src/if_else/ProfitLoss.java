package if_else;
import java.util.Scanner;

public class ProfitLoss {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter cp: ");
        int cp = sc.nextInt(); // cost price
        System.out.println("Enter sp: ");
        int sp = sc.nextInt(); // selling price

        if(sp > cp ) System.out.println("Profit is " +(sp-cp));
        if(cp>sp) System.out.println("Loss is " + (cp-sp));
        if(sp == cp) System.out.println("No Profit No Loss");

    }
}
