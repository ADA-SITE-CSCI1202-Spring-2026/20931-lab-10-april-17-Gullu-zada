import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Product {
    String name;
    double price;
    boolean inStock;

    // Constructor
    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    // toString method
    public String toString() {
        return name + " - $" + price + " - " + (inStock ? "In Stock" : "Out of Stock");
    }
}

public class Main {
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Laptop", 900, true));
        list.add(new Product("Mouse", 25, true));
        list.add(new Product("Keyboard", 45, false));
        list.add(new Product("Headphones", 40, true));
        list.add(new Product("Monitor", 150, true));

        System.out.println("Before filtering:");
        for (Product p : list) {
            System.out.println(p);
        }

        // Predicate (single-statement lambda)
        Predicate<Product> isAffordable = p -> p.price < 50 && p.inStock;

        // remove expensive or unavailable items
        list.removeIf(p -> !isAffordable.test(p));

        System.out.println("\nAfter filtering:");
        for (Product p : list) {
            System.out.println(p);
        }
    }
}
