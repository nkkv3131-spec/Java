import java.util.ArrayList;
import java.util.List;

class Movie {
    private String title;
    private String director;
    private List<String> actors;
    private List<String> reviews = new ArrayList<String>();

    public Movie(String title, String director, List<String> actors) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<String>(actors);
    }
    public void addReview(String review) { reviews.add(review); }
    public List<String> getReviews() { return new ArrayList<String>(reviews); }
    public void display() {
        System.out.println(title + " | Director: " + director + " | Actors: " + actors);
        System.out.println("Reviews: " + getReviews());
    }
}

public class Exercise17 {
    public static void main(String[] args) {
        List<String> actors = new ArrayList<String>();
        actors.add("Actor One");
        actors.add("Actor Two");
        Movie movie = new Movie("Example Movie", "A. Director", actors);
        movie.addReview("Excellent story.");
        movie.addReview("Great performances.");
        movie.display();
    }
}
