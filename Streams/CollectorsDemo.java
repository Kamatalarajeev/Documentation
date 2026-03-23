import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
public class CollectorsDemo {
    public static void main(String[] args) {
        // Collectors is a utility class

        //Collecting to a list
        List<String> names = Arrays.asList("Alice","bob","charlie");
        List<String> res=names.stream()
        .filter(name->name.startsWith("A"))
        .map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(res);


        // Collecting to a set
        List<Integer> num=Arrays.asList(1,2,2,3,4,5,6);
        Set<Integer> result=num.stream()
        .collect(Collectors.toSet());
        System.out.println(result);
        
        
        //Joining strings
        String concat=names.stream()
        .map(String::toUpperCase)
        .collect(Collectors.joining(""));
        System.out.println(concat);

        // Summerizing data
        // (sum,min,max,avg,count)
        List<Integer> numbers=Arrays.asList(2,6,7,4,8);
        IntSummaryStatistics stats=numbers.stream()
        .collect(Collectors.summarizingInt(x->x));
        System.out.println("Sum: "+stats.getSum());
        System.out.println("Min: "+stats.getMin());
        System.out.println("Max: "+stats.getMax());
        System.out.println("Average: "+stats.getAverage());
        System.out.println("Count: "+stats.getCount());

        // Calculating averaging
        double avg=numbers.stream()
        .collect(Collectors.averagingInt(x->x));
        System.out.println("Average: "+avg);


        // Grouping elements
        List<String> names1=Arrays.asList("Raj","Ram","Champ","hello","World","get","set");
        System.out.println(names1.stream().collect(Collectors.groupingBy(x->x.length())));
        System.out.println(names1.stream().collect(Collectors.groupingBy(String::length)));
        // To process that groups
        System.out.println(names1.stream().collect(Collectors.groupingBy(String::length , Collectors.joining(","))));
        System.out.println(names1.stream().collect(Collectors.groupingBy(String::length , Collectors.counting())));


        // Partitioning elements
        // It will divide the streams into two groups (true or false) based on predicate
        System.out.println(names1.stream().collect(Collectors.partitioningBy(x->x.length()>3)));

        // Mapping and collecting
        System.out.println(names1.stream().collect(Collectors.mapping(x->x.toUpperCase(), Collectors.toList())));
        


    }
}
