package Array;

public class Maximum_Elements {
  public  static void main(String[] args) {
      int[] arr ={87,56,54,63,65,69};
      int max = arr[0];
//      for (int i = 1; i < arr.length ; i++) {

      max = arr[0];

          for (int i = 0; i < arr.length ; i++) {
              if(arr[i] > max){
                  max = arr[i];
              }
          }
      System.out.print("Maximum element is: " +max);

    }
}
