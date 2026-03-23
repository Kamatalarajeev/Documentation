package QUEUE3;
import java.util.PriorityQueue;

public class PriorityDemo {
    public static void main(String[] args) {
        // It is a part of queue interface
        // It orders elements based on natural ordering (For premitive lowest first).
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(1);
        pq.add(15);
        pq.add(78);
        pq.add(30);
        pq.add(16);
        while(!pq.isEmpty()){
            System.out.print(pq.poll()+" ");
        }
        // System.out.println(pq);

        // Internal working
        //Priority Queue implemented by min-heap for Natural Ordering.


        
    }
    
}
