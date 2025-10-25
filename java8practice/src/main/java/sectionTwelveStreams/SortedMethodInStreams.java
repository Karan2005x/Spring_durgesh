package sectionTwelveStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SortedMethodInStreams {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<Integer>();
        l.add(0);l.add(10);
        l.add(20);l.add(5);
        l.add(15);l.add(25);
        System.out.println( "Before Sorting : " + l);
        System.out.println();

        List l1 = l.stream().sorted().collect(Collectors.toList());
        System.out.println("Natural Sorting Order : " + l1);
        System.out.println();

        List<Integer> l2 = l.stream().sorted((i1,i2)-> -i1.compareTo(i2)).collect(Collectors.toList());
        System.out.println("Customized Sorting Reverse Order " + l2);
    }
}
