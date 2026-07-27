package Functions;

import java.util.Scanner;

public class Maxof2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxi = getMax(70, 89);
        System.out.println("maximum value is:" + maxi);
    }
    public static int getMax(int a, int b){
        if(a>b)
            return a;
        else
            return b;

    }
    public static int getMin(int a, int b){
        if(a<b)
            return a;
        else{
              return b;
        }

    }

}
