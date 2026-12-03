package JavaCollection_fk;

import java.util.ArrayDeque;
import java.util.Deque;

public class Stack_Basics {
    static void main(String[] args) {
        Deque<Integer>stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack);

        stack.pop();
        System.out.println(stack);
        stack.peek();
        System.out.println(stack.peek());
    }
}
