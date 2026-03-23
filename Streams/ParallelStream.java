import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
// import java.util.stream.Collectors;
public class ParallelStream {
    public static void main(String[] args) {
        // It is a type of stream which enables parallel processing of data.
        // Allowing multiple thread to process parts of stream simultaneosly.
        // It can significantly improve performace for large data sets
        // Work load is distributd across multiple threads. 
        long start=System.currentTimeMillis();
        List<Integer> num=Stream.iterate(1,x->x+1).limit(20000).toList();
        @SuppressWarnings("unused")
        List<Long> res=num.stream().map(ParallelStream::fact).toList();
        // System.out.println(res);
        long end=System.currentTimeMillis();
        System.out.println("Time taken by sequential stream is "+(end-start)+" ms");

        start=System.currentTimeMillis();
        res=num.stream().parallel().map(ParallelStream::fact).toList();
        end=System.currentTimeMillis();
        System.out.println("Time taken by parallel stream is "+(end-start)+" ms");
        // Parallel stream are useful when we are doing CPU intensive tasks and we have large data sets to process.
        //They may add overhead to simple tasks or small data due to thread management and context switching


        System.out.println("----------------------------------------Cumulative sum-------------------------------------------");
        // Cumulative sum
        //[1,2,3,4,5] == [1,3,6,10,15]
        List<Integer> l=Arrays.asList(1,2,3,4,5);
        // int sum=0;
        AtomicInteger sum=new AtomicInteger(0);
        // @SuppressWarnings("unused")
        List<Integer> cumulativesum=l.parallelStream().map(sum::addAndGet).toList();
        System.out.println("Expected cumulative sum: [1,3,6,10,15]");
        System.out.println("Actual cumulative sum: "+cumulativesum);
    }
    private static long fact(int n){
        long res=1;
        for(int i=2;i<=n;i++){
            res*=i;
        }
        return res;
    }
    
}
