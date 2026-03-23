package SetOverview;
import java.util.Collections;
import java.util.HashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class prog1 {
    public static void main(String[] args) {
        // Time taken to add,remove,search elements is O(1).
        // Set does not contain duplicate elements.
        // Set does not maintain order of elements.
        // Map -> HashMap, LinkedHashMap, TreeMap, EnumMap
        // Set -> HashSet, LinkedHashSet, TreeSet, EnumSet
        Set<Integer> set=new HashSet<>();
        set.add(78);
        set.add(183);
        set.add(1);
        set.add(2);
        set.add(1);
        set.add(45);
        set.add(4);
        set.add(2);
        System.out.println(set);

        // Getting elements in sorted order
        Set<Integer> set1=new TreeSet<>();
        set1.add(78);
        set1.add(183);
        set1.add(1);
        set1.add(2);
        set1.add(1);
        set1.add(45);
        set1.add(4);
        set1.add(2);
        System.out.println("Set printed using TreeSet: "+set1);


        // To access elements faster
        NavigableSet<Integer> s=new TreeSet<>();
        s.add(78);
        s.add(183);
        s.add(1);
        s.add(2);
        s.add(1);
        s.add(45);
        s.add(4);
        s.add(2);
        System.out.println(s.higher(45));
        System.out.println(s.ceiling(78));
        System.out.println(s.contains(2));
        System.out.println(s.remove(1));
        System.out.println(s.floor(2));
        for(int i:s) {
            System.out.print(i+ " ");
        }
        System.out.println();


        // For thread safety 
        Set<Integer> syncSet=Collections.synchronizedSet(new TreeSet<>());
        synchronized (syncSet){
            syncSet.add(78);
            syncSet.add(128);
            syncSet.add(1);
            syncSet.add(3);
            syncSet.add(7);
            for(Integer i:syncSet){
                System.out.print(i+" ");
            }
        }
    }
}
