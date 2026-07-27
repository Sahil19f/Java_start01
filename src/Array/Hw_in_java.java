package Array;

public class Hw_in_java {
 public   static void main(String[] args) {
     int[] arr = {20,21,22,23,24,25,26};
     int[] result = new int[arr.length];
     for (int i = 0; i < arr.length  ; i++) {
         if ( i % 2 == 0) {
             result [i] = arr[i] + 10;

         } else{
             result[i] = arr[i] * 2;
         }
         System.out.print(result[i]+ " ");


     }
     System.out.println();



    }
}
