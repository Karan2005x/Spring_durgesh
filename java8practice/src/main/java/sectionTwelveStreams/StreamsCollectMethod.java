package sectionTwelveStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsCollectMethod {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Pawan");
        l.add("Ravi Teja");
        l.add("Chiranjan");
        l.add("Venkatesh");
        l.add("Nagarjuna");
        System.out.println(l);
        System.out.println();
        List<String> l1 = l.stream().filter(s->s.length()>=9).collect(Collectors.toList());
        System.out.println(l1);
        System.out.println();
        List<String> l2 = l1.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
        System.out.println(l2);


    }
}
