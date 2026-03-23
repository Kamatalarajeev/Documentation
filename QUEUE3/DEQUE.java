package QUEUE3;

import java.util.ArrayDeque;
import java.util.Deque;

public class DEQUE {
    public static void main(String[] args) {
        // Double ended queue
        // It can insert and delete the elements from start and end.
        // Versatile because it has both queue and stack functionality

        /*
        INSERTION METHODS
        addFirst()
        addLast()
        offerFirst()
        offerLast()
        */
        Deque<Integer> dq=new ArrayDeque<>(); // Faster. Low memory
        dq.addFirst(5);
        dq.addLast(20);
        dq.offerFirst(1);
        dq.offerLast(2);
        // 1,5,20,2
        System.out.print(dq+" ");
        System.out.println();
        System.out.println(dq.getFirst()); // 1
        System.out.println(dq.getLast()); // 2
        dq.removeFirst(); // 1
        dq.pollLast(); // 2
        System.out.println(dq); // [5,20]

        /*
        EXAMINATION METHODS
        getFirst();
        getLast();
        peekFirst();
        peekLast();
        */

        /*
        STACK OPERATIONS
        push();
        pop();
        */
        
    }
}
