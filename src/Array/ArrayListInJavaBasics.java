package Array;

import java.util.ArrayList;

public class ArrayListInJavaBasics {
 public   static void main(String[] args) {
     ArrayList<Integer> arr = new ArrayList<>();
     arr.add(25);
     arr.add(23);
     arr.add(18);
     arr.add(5);
     arr.add(10);
     System.out.println(arr.get(2)); // arr[2]
     arr.set(3,50); // arr[3] = 50
     System.out.println(arr); // not traversing the array by ourselves
     int n =arr.size(); //arr.length
     for (int i = 0; i <n ; i++) {
         System.out.print(arr.get(i)+" ");

     }
//   for(int ele:arr){
//         System.out.println(ele+" ");
//     }
//     System.out.println();
     // 25 21 18 50 10
     arr.add(78);
     arr.add(1,100);
     System.out.print(arr);



    }
}
