package sectionFiveDefaultMethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemoThreeCollection {
    public static void main(String[] args) {

        Predicate<Collection> P = collType -> collType.isEmpty();

       //     List<String> listOfString = new ArrayList<String>();


        List<String> listOfString = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve",
                                                "Frank", "Grace", "Hank", "Ivy", "Jack", "Karen",
                                                "Leo", "Mona", "Nate", "Olive", "Paul", "Quinn",
                                                "Rose", "Steve", "Tina");

        System.out.println(P.test(listOfString));


    }
}
