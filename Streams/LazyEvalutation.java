import java.util.Arrays;
import java.util.List;
import java.util.stream.*;
public class LazyEvalutation {
    public static void main(String[] args) {
        List<String> names =Arrays.asList("Alice","Bob","Champ");
        Stream<String> s=names.stream()
            .filter(name->{
                System.out.println("Filtering:"+names);
                return name.length()>3;
            });
            System.out.println("Before terminal operation");

            List<String> res=s.collect(Collectors.toList());
            System.out.println("After terminal operation");
            System.out.println(res);
        
        
    }
}
