package JavaCollection_fk;

import java.util.PriorityQueue;

import java.util.Queue;

public class PriorityQueue_Basics {

 public   static void main(String[] args) {

        Queue<Integer> pq = new PriorityQueue<>();
//       Queue<Integer> pq = new PriorityQueue_Basics<>();

        // default behaviour -> Integers -> Less value -> high priority -> minnHeap
        pq.offer(40);
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());


    }
}
