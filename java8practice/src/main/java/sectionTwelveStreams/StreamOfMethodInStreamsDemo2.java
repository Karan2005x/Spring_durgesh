package sectionTwelveStreams;

import java.util.stream.Stream;

public class StreamOfMethodInStreamsDemo2 {
    public static void main(String[] args) {
        Double [] d = {10.0,10.1,10.2,10.3,10.4};
        Stream<Double> s1 = Stream.of(d);
        s1.forEach(System.out::println);
    }
}
