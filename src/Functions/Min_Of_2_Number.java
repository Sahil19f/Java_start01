package Functions;

import java.util.Scanner;

public class Min_Of_2_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mini = getMin(30, 50);
        System.out.println("Min value is:" + mini);

    }

    public static int getMin(int a, int b) {
        if (a < b)
            return a;
        else {
            return b;
        }
    }

    public static double getAverage(int a, int b) {
        double avg = (double) (a + b) / 2;

        return avg;
    }
}
