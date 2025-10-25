package sectionTwelveStreams;

import java.util.ArrayList;

public class MinAndMaxInStreams {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<Integer>();
        l.add(0);l.add(10);
        l.add(20);l.add(5);
        l.add(15);l.add(25);
        System.out.println(l);

        Integer min = l.stream().min((i1,i2)->i1.compareTo(i2)).get();
        System.out.println("Minimum Value is : " + min);
        System.out.println();

        System.out.println(l);
        Integer max = l.stream().max((i1,i2)->i1.compareTo(i2)).get();
        System.out.println("Maximum Value is : " + max);


    }
}
