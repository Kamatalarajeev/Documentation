package QUEUE3;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
public class Main {
    public static void main(String[] args) {
        // Implementing queue using LinkedList.
        LinkedList<Integer> l=new LinkedList<>();
        l.addLast(1); // enqueue
        l.addLast(2);
        l.addLast(3);
        l.addLast(4);
        l.removeFirst(); // dequeue
        System.out.println(l); 
        Integer i=l.getFirst(); // peek
        System.out.println("Element placed at top: "+i);

        // FIFO
        // QUeue is an interface. LinkedList implements deque(double ended queue) --> it extends queue.
        // to get the top value: q.poll()
        // to add the value: q.add()
        // queue adds the element at the end
        // queue removes the element at the begining
        Queue<Integer> q=new LinkedList<>();
        //Methods to add an element
        q.add(1); // enqueue
        q.offer(2);
        // Methods to remove an element
        q.remove(); // dequeue
        q.poll();


         System.out.println(q); 
        // Integer j=q.element(); // peek
        // System.out.println("Element placed at top: "+j);

        Queue<Integer> queue=new ArrayBlockingQueue<>(2);
        queue.add(1); // true
        queue.offer(2); // true

        queue.offer(3); // will not throw any error. true
        // queue.add(4); // throws expection

        System.out.println(queue); 


    }
}
