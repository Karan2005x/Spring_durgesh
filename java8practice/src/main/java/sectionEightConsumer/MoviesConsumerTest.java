package sectionEightConsumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class MoviesConsumerTest {


    public static void main(String[] args) {

        Movies obj = new Movies();
        List<Movies> listMovies = new ArrayList<Movies>();

        List<Movies> list = obj.populate(listMovies);

        Consumer<Movies> con = movie-> System.out.println("Movie Name " + movie.name + "Hero Name " + movie.hero + "Heroin Name " + movie.heroine);

        for(Movies m : list)
        {
            con.accept(m);
        }

    }


}


class Movies {

    public Movies() {
    }

    String name;
    String hero;
    String heroine;

    public Movies(String name, String hero, String heroine) {
        this.name = name;
        this.hero = hero;
        this.heroine = heroine;
    }

    @Override
    public String toString() {
        return "Movies{" +
                "name='" + name + '\'' +
                ", hero='" + hero + '\'' +
                ", heroine='" + heroine + '\'' +
                '}';
    }

    public  List<Movies> populate(List<Movies> movieList)
    {
        movieList.add(new Movies("Inception", "Leonardo DiCaprio", "Marion Cotillard"));
        movieList.add(new Movies("Titanic", "Leonardo DiCaprio", "Kate Winslet"));
        movieList.add(new Movies("The Dark Knight", "Christian Bale", "Maggie Gyllenhaal"));
        movieList.add(new Movies("Avengers: Endgame", "Robert Downey Jr.", "Scarlett Johansson"));
        movieList.add(new Movies("The Matrix", "Keanu Reeves", "Carrie-Anne Moss"));
        movieList.add(new Movies("Iron Man", "Robert Downey Jr.", "Gwyneth Paltrow"));
        movieList.add(new Movies("Spider-Man: No Way Home", "Tom Holland", "Zendaya"));
        movieList.add(new Movies("Mission: Impossible – Fallout", "Tom Cruise", "Rebecca Ferguson"));
        movieList.add(new Movies("Interstellar", "Matthew McConaughey", "Anne Hathaway"));
        movieList.add(new Movies("Wonder Woman", "Chris Pine", "Gal Gadot"));

        return movieList;
    }
}