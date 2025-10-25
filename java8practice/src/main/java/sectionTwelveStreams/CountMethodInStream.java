package sectionTwelveStreams;

import java.util.ArrayList;

public class CountMethodInStream {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Pawan");
        l.add("RaviTeja");
        l.add("Chiranjan");
        l.add("Venkatesh");
        l.add("Nagarjuna");
        System.out.println(l);
        System.out.println();
        long count = l.stream().filter(s->s.length()>=9).count();
        System.out.println(count);
    }
}
