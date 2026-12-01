import java.util.ArrayList;
import java.util.List;

class Product {
    private String name;
    private int quantity;

    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = Math.max(0, quantity);
    }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = Math.max(0, quantity); }
    public String toString() { return name + " - Quantity: " + quantity; }
}

class Inventory {
    private List<Product> products = new ArrayList<Product>();
    public void addProduct(Product product) { products.add(product); }
    public boolean removeProduct(String name) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }
    public void showLowInventory(int threshold) {
        for (Product p : products)
            if (p.getQuantity() < threshold) System.out.println(p);
    }
}

public class Exercise13 {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product("Pen", 4));
        inventory.addProduct(new Product("Notebook", 20));
        inventory.addProduct(new Product("Pencil", 2));
        System.out.println("Products with low inventory:");
        inventory.showLowInventory(5);
    }
}
