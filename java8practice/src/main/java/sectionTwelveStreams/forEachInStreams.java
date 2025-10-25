package sectionTwelveStreams;

import java.util.ArrayList;

public class forEachInStreams {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("A");
        l.add("BB");
        l.add("CCC");

        l.stream().forEach(s->System.out.println(s));
        l.stream().forEach(System.out::println);

    }
}
