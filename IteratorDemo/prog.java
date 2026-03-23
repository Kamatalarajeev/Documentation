package IteratorDemo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class prog {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        for(int i:l){
            System.out.println(i);
        }
        Iterator<Integer> iterator=l.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }


        List<Integer> num=new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);
        num.add(4);
        // for(int i:num){
        //     System.out.println(i);
        // }

        Iterator<Integer> it=num.iterator();
        while(it.hasNext()){
            if(it.next()%2==0){
                it.remove();
            }
        }
        System.out.println(num);
    }
    
}
