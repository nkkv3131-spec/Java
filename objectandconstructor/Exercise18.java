import java.util.LinkedHashMap;
import java.util.Map;

class Restaurant {
    private Map<String, Double> menu = new LinkedHashMap<String, Double>();
    private java.util.List<Integer> ratings = new java.util.ArrayList<Integer>();

    public void addMenuItem(String item, double price) {
        if (price >= 0) menu.put(item, price);
    }
    public boolean removeMenuItem(String item) { return menu.remove(item) != null; }
    public void addRating(int rating) {
        if (rating >= 1 && rating <= 5) ratings.add(rating);
    }
    public double averageRating() {
        if (ratings.isEmpty()) return 0.0;
        int total = 0;
        for (int rating : ratings) total += rating;
        return (double) total / ratings.size();
    }
    public void display() {
        System.out.println("Menu: " + menu);
        System.out.printf("Average rating: %.2f%n", averageRating());
    }
}

public class Exercise18 {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        restaurant.addMenuItem("Pizza", 250);
        restaurant.addMenuItem("Pasta", 180);
        restaurant.removeMenuItem("Pasta");
        restaurant.addRating(5);
        restaurant.addRating(4);
        restaurant.addRating(3);
        restaurant.display();
    }
}
