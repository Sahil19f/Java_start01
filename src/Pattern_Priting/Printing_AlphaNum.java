package Pattern_Priting;

public class Printing_AlphaNum {
    public static void main(String[] args) {

        int rows = 5;

        for (int i = 1; i <= rows; i++) {

            // Number pattern for odd rows
            for (int j = 1; j <= i; j++) {
                if (i % 2 != 0) {
                    System.out.print(j + " ");
                } else {
                    System.out.print((char) ('A' + j - 1) + " ");
                }
            }

            System.out.println();
        }
    }


}
