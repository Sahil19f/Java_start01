package if_else;

import java.util.Scanner;

public class Practice_elseif {
    public static void main(String[]args){
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int a = sb.nextInt();
        if(a%3 == 0 && a%5 == 0) {
            System.out.println("REbel kid");
        } else if (a%3==0) {
            System.out.println("banu");
        }else if(a%5 ==0) {
            System.out.println("Riva");
        } else{
            System.out.println("Isha");

        }


    }


}



