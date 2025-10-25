package testprograms;



import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DateExample {
    public static void main(String[] args) {



        List<String> names = Arrays.asList("Alice", "Bob", "Alice", "David", "Bob");


        List<String> duplicates = names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Duplicates: " + duplicates);

    }
}
