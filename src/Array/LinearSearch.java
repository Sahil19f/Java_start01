package Array;

public class LinearSearch {
  public  static void main(String[] args) {
      int[] arr = {12,3,27,53,19,63,6,53};
      int target = 19;
      boolean flag = false; // false means target array me hai
      for (int i = 0; i < arr.length ; i++) {
          if(arr[i]== target){
              flag = true; // true means target array me hai
              break;
          }

      }
      if(flag) System.out.println("Target exists in Array");
      else System.out.println("Target missing in Array");

    }
}
