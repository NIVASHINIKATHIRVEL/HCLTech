import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
class Pair<K, V> {
    private K key;
    private V value;
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void display() {
        System.out.println("Key: " + key + ", Value: " + value);
    }
}

class Box<T extends Number> {
    private T value;
    public Box(T value) {
        this.value = value;
    }
    public double getDoubleValue() {
        return value.doubleValue();
    }
}
public class GenericToolkit {
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static void printItems(List<?> items) {
        System.out.println("List items: " + items);
    }
    public static double sumNumbers(List<? extends Number> numbers) {

        double sum = 0;

        for (Number number : numbers) {
            sum += number.doubleValue();
        }

        return sum;
    }

    // Lower bounded wildcard: accepts Integer or its superclasses
    public static void addIntegers(List<? super Integer> numbers) {
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
    }

    // 5. Product class for CSV data
    static class Product {

        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + price;
        }
    }

    // 6. Read products.csv using try-with-resources
    public static void readProducts() {

        List<Product> products = new ArrayList<>();

        System.out.println("\nPRODUCT DETAILS FROM CSV");

        try (BufferedReader reader =
                Files.newBufferedReader(Paths.get("products.csv"))) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    System.out.println("Invalid CSV row: " + line);
                    continue;
                }

                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                double price = Double.parseDouble(data[2].trim());

                products.add(new Product(id, name, price));
            }

            for (Product product : products) {
                System.out.println(product);
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading products.csv: "
                    + e.getMessage());
        }
    }

    // 7. Custom AutoCloseable resource
    static class DemoResource implements AutoCloseable {

        private String name;

        public DemoResource(String name) {
            this.name = name;
            System.out.println(name + " opened");
        }

        @Override
        public void close() {
            System.out.println(name + " closed");
        }
    }

    // 8. Demonstrate resource closing order
    public static void demonstrateCloseOrder() {

        System.out.println("\nAUTOCLOSEABLE DEMONSTRATION");

        try (DemoResource outer = new DemoResource("Outer Resource")) {

            try (DemoResource inner =
                    new DemoResource("Inner Resource")) {

                System.out.println("Resources are being used");

            }
        }
    }

    public static void main(String[] args) {

        // Pair demonstration
        System.out.println("1. GENERIC PAIR");

        Pair<Integer, String> pair =
                new Pair<>(101, "Java");

        pair.display();

        // Box demonstration
        System.out.println("\n2. BOUNDED GENERIC BOX");

        Box<Integer> integerBox = new Box<>(100);

        System.out.println("Box value: "
                + integerBox.getDoubleValue());

        // max demonstration
        System.out.println("\n3. GENERIC MAX METHOD");

        System.out.println("Maximum Integer: " + max(25, 40));
        System.out.println("Maximum String: " + max("Apple", "Mango"));

        // Wildcard demonstrations
        System.out.println("\n4. WILDCARD METHODS");

        List<String> names = Arrays.asList("Arun", "Priya", "Kavin");

        printItems(names);

        List<Integer> marks = Arrays.asList(80, 90, 70);

        System.out.println("Sum of marks: " + sumNumbers(marks));

        List<Number> numberList = new ArrayList<>();

        addIntegers(numberList);

        System.out.println("Added integers: " + numberList);

        // CSV demonstration
        readProducts();

        // AutoCloseable demonstration
        demonstrateCloseOrder();
    }
}
