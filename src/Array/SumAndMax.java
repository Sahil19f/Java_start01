package Array;

public class SumAndMax {
    public static void main(String[]args){
        int[] arr ={2,3,4,5};
       int sum = 0;
       // long product = 1;
       for (int i = 0; i <arr.length ; i++) {
      //  for (int element :arr){
           // product*= element;



            sum += arr[i];

        }
        System.out.println(sum);
       // System.out.println(product);
    }
}
