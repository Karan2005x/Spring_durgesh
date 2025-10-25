package sectionEightConsumer;

import java.util.function.Consumer;

public class ConsumerChaining {
    public static void main(String[] args) {
        Consumer<Movie> con1 = m-> System.out.println("Movie " + m.name + "is ready to release");
        Consumer<Movie> con2 = m-> System.out.println("Movie " + m.name + "is just released and it is : " + m.result);
        Consumer<Movie> con3 = m-> System.out.println("Movie " + m.name + "information Storing in the database");

        Consumer<Movie> ChainedC = con1.andThen(con2).andThen(con3);

        Movie m1 = new Movie("Bahubali","Hit");
        ChainedC.accept(m1);

        Movie m2 = new Movie("Spider","Flop");
        ChainedC.accept(m2);

    }

}
class Movie{
    String name;
    String result;

    public Movie(String name, String result) {
        this.name = name;
        this.result = result;
    }
}
