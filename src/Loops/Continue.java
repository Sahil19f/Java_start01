package Loops;

public class Continue {
    static void main(String[] args) {
        for (int i = 1; i <=20 ; i++) {
            System.out.println(i);
            if(i==13)continue; //continue means skip

            System.out.println("Good Morning");

        }
    }
}
