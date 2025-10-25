package sectionEightConsumer;

import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<String> con = s-> System.out.println(s);
        con.accept("Hello");
        con.accept("Durga Software");
    }
}
