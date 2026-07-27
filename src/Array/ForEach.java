package Array;

public class ForEach {
 public   static void main(String[] args) {
     int[] arr = {5, 6, 2, 6, 9};
//     for (int ele : arr) {
//         System.out.print(ele + " ");
//     }

// }
     for(int ele : arr){ // isme element ko badal nhi sakte hai
         ele *= 2;

     }
     for(int ele :arr){
         System.out.print(ele+" ");  // array ke element ki ek copy banti hai
     }

     }
}
