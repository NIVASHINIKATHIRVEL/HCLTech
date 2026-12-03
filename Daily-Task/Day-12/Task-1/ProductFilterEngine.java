
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Product {

    private int id;
    private String name;
    private String category;
    private double price;
    private boolean inStock;

    public Product(int id, String name, String category,
                   double price, boolean inStock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.inStock = inStock;
    }

    // Default product factory
    public static Product createDefault() {
        return new Product(107, "USB Cable", "Electronics",
                250.0, true);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }

    @Override
    public String toString() {
        return "Product{id=" + id
                + ", name='" + name + '\''
                + ", category='" + category + '\''
                + ", price=" + price
                + ", inStock=" + inStock
                + '}';
    }
}

public class ProductFilterEngine {

    public static void main(String[] args) {

        // 1. Create product list
        List<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop",
                "Electronics", 45000, true));

        products.add(new Product(102, "Mouse",
                "Electronics", 750, true));

        products.add(new Product(103, "Chair",
                "Furniture", 3500, true));

        products.add(new Product(104, "Keyboard",
                "Electronics", 1500, false));

        products.add(new Product(105, "Table",
                "Furniture", 8000, true));

        products.add(new Product(106, "Headphones",
                "Electronics", 2500, true));

        // 2. Predicate: individual filtering conditions

        double maxPrice = 50000;
        String requiredCategory = "Electronics";

        Predicate<Product> priceFilter =
                product -> product.getPrice() <= maxPrice;

        Predicate<Product> categoryFilter =
                product -> requiredCategory.equalsIgnoreCase(
                        product.getCategory());

        // Method reference
        Predicate<Product> stockFilter = Product::isInStock;

        // 3. Compose predicates using AND
        Predicate<Product> combinedFilter =
                priceFilter.and(categoryFilter).and(stockFilter);

        System.out.println("Filtered Products:");

        products.stream()
                .filter(combinedFilter)
                .forEach(System.out::println);

        // 4. Function: transform product names
        Function<Product, String> getProductName =
                Product::getName;

        Function<Product, String> transformName =
                getProductName.andThen(String::toUpperCase);

        System.out.println("\nTransformed Product Names:");

        products.stream()
                .filter(combinedFilter)
                .map(transformName)
                .forEach(System.out::println);

        // 5. Consumer: print product details
        Consumer<Product> printProduct =
                System.out::println;

        System.out.println("\nPrinting Using Consumer:");

        products.stream()
                .filter(combinedFilter)
                .forEach(printProduct);

        // 6. Supplier: create a default product
        Supplier<Product> defaultProductSupplier =
                Product::createDefault;

        Product defaultProduct = defaultProductSupplier.get();

        products.add(defaultProduct);

        System.out.println("\nDefault Product Created:");

        printProduct.accept(defaultProduct);

        // 7. Display total product count
        System.out.println("\nTotal Products: " + products.size());
    }
}
