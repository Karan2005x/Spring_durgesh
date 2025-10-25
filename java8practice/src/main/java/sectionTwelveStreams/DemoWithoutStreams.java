package sectionTwelveStreams;

import java.util.ArrayList;
import java.util.List;

public class DemoWithoutStreams {
    public static void main(String[] args) {
    List<Integer> l = new ArrayList<Integer>();
        l.add(0);l.add(10);
        l.add(20);l.add(5);
        l.add(15);l.add(25);
        System.out.println(l);

        List<Integer> l1 = new ArrayList<Integer>();
        for (Integer I1: l){
            if (I1%2==0){
                 l1.add(I1);
            }
        }
        System.out.println(l1);
    }
}
