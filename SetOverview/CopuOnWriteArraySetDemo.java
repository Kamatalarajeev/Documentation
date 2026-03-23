package SetOverview;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
public class CopuOnWriteArraySetDemo{
    public static void main(String[] args) {
        // Thread safe
        // Copy-on-Write machanism
        // Don't have any duplicates
        // Iterators don't not reflect modifications

        CopyOnWriteArraySet<Integer> set=new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> list=new ConcurrentSkipListSet<>();

        for(int i=1;i<=5;i++){
            set.add(i);
            list.add(i);
        }
        System.out.println("Intial Set: "+set);
        System.out.println("Intial list: "+list);


        // Modifying the set and list
        for(Integer num:set){
            System.out.println("Reading the Set: "+num);
            set.add(10); // will not affect the iterator
        }
        System.out.print(set+" ");
        System.out.println("Size of the set is: "+set.size());

        for(Integer num:list){
            System.out.println("Reading the list: "+num);
            list.add(10);
        }
    }
    
}