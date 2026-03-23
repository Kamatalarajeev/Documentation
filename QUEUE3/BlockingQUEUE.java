package QUEUE3;
import java.util.Comparator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

class Producer implements Runnable{
    private BlockingQueue<Integer> q;
    private int val;

    public Producer(BlockingQueue<Integer> q){
        this.q=q;
    }
    public void run(){
        while (true) { 
            try {
            System.out.println("Producer : produced"+val);
            q.put(val++);
            Thread.sleep(500);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }

        }
    }

}

class Consumer implements Runnable{
    private BlockingQueue<Integer> q;

    public Consumer(BlockingQueue<Integer> q){
        this.q=q;
    }
    @SuppressWarnings({"UseSpecificCatch"})
    @Override
    public void run(){
        while (true) { 
            try {
                Integer val=q.take();
            System.out.println("Consumer : consumed"+val);
            Thread.sleep(1000);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }

        }
    }

}

public class BlockingQUEUE{
    public static void main(String[] args) {
        // It is thread safe
        BlockingQueue<Integer> bq=new ArrayBlockingQueue<>(5); // it is mandatory that there should be given a size
        //low memory overhead.
        // Uses a single lock for enqueue and dequeue operations.


        BlockingQueue<Integer> bq1=new LinkedBlockingQueue<>(); // Here it is optional
        // Uses two locks for enqueue and dequeue operations
        // Higher concurrency b/w producer and consumer

        BlockingQueue<Integer> bq2 =new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        //  Unbounded
        //  Natural Ordering 
        //  Binary heap as array and grow dynamically.
        bq2.add(1);
        bq2.add(2355);
        bq2.add(584);
        bq2.add(3);
        System.out.println(bq2);

        Thread producer=new Thread(new Producer(bq));
        Thread consumer=new Thread(new Consumer(bq));
        producer.start();
        consumer.start();




        // It wait for queue to become empty / wait for space
        // Simplify concurrency problems like producer consumer
        // Standard Queue
        // If elements are:
          // Full (No waiting it will add)
          // if Empty (No waiting it will remove
        // Blocking Queue:
          // put --> Blocks if queue is full until space is available
          // take --> Blocks if queue is empty until there is an element
          // offer --> Wait for the space, util the space is available



    }
}