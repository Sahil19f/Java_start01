package JavaCollection_fk;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeueBasics {
    static void main(String[] args) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(20);
        q.offerFirst(5);
        q.offer(50);
        System.out.println(q);

        q.pollLast();
        System.out.println(q);
        q.pollFirst();
        System.out.println(q);

        System.out.println(q.size());

        System.out.println(q.peek());
        System.out.println(q.peekFirst());
        System.out.println(q.peekLast());


    }
}
