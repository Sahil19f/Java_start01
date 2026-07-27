package Array;

public class Minimum_Elements {
    public static void main(String[] args) {
        int[] arr = {9, 34, 56, 3, 45, 67};
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];

            }


        }
        System.out.println("Minimum Element is: " + min);

    }

}