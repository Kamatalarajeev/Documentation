import java.util.Arrays;
import java.util.stream.IntStream;

public class PremitiveStreams {
    public static void main(String[] args) {
        int num[]={1,2,3,4,5};
        IntStream s= Arrays.stream(num);
        System.out.println(s.sum());

        System.out.println(IntStream.range(1,5).boxed().toList());
        System.out.println(IntStream.rangeClosed(1,5).boxed().toList());
    }
    
}
