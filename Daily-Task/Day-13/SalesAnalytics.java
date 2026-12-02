
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class SalesAnalytics {

    private static final List<String> CUSTOMERS = Arrays.asList(
            "Arun", "Priya", "Kumar", "Divya", "Rahul",
            "Meena", "Karthik", "Sneha", "Vijay", "Anu"
    );

    private static final List<String> CATEGORIES = Arrays.asList(
            "Electronics", "Clothing", "Books", "Furniture"
    );

    private static final List<String> PRODUCTS = Arrays.asList(
            "Laptop", "TShirt", "JavaBook", "Chair",
            "Mouse", "Jeans", "SQLBook", "Table"
    );

    private static final List<String> STATUSES = Arrays.asList(
            "COMPLETED", "PENDING", "CANCELLED"
    );

    public static void main(String[] args) {

        List<Order> orders = generateOrders();

        System.out.println("Total Orders: " + orders.size());

        // 1. Revenue grouped by category
        Map<String, Double> revenueByCategory =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCategory,
                                Collectors.summingDouble(Order::getRevenue)
                        )
                );

        System.out.println("\n1. Revenue by Category:");
        revenueByCategory.forEach(
                (category, revenue) ->
                        System.out.printf("%s : Rs. %.2f%n",
                                category, revenue)
        );

        // 2. Top 3 customers by total revenue
        Map<String, Double> revenueByCustomer =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(Order::getRevenue)
                        )
                );

        System.out.println("\n2. Top 3 Customers:");

        revenueByCustomer.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue()
                        .reversed())
                .limit(3)
                .forEach(System.out::println);

        // 3. Partition orders by completed / not completed
        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream().collect(
                        Collectors.partitioningBy(
                                order -> order.getStatus().equals("COMPLETED")
                        )
                );

        System.out.println("\n3. Orders Partitioned by Status:");
        System.out.println("Completed: "
                + partitionedOrders.get(true).size());
        System.out.println("Not Completed: "
                + partitionedOrders.get(false).size());

        // Additional status-wise report
        Map<String, Long> ordersByStatus =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getStatus,
                                Collectors.counting()
                        )
                );

        System.out.println("\nOrders by Each Status:");
        ordersByStatus.forEach(
                (status, count) ->
                        System.out.println(status + " : " + count)
        );

        // 4. Average basket size (total quantity per order)
        double averageBasketSize =
                orders.stream().collect(
                        Collectors.averagingInt(Order::getQuantity)
                );

        System.out.println("\n4. Average Basket Size: "
                + averageBasketSize + " items per order");

        // 5. Comma-separated distinct product list
        String productList =
                orders.stream()
                        .map(Order::getProduct)
                        .distinct()
                        .collect(Collectors.joining(", "));

        System.out.println("\n5. Products Sold:");
        System.out.println(productList);

        // 6. CPU-heavy sequential vs parallel processing
        long sequentialStart = System.nanoTime();

        long sequentialResult = orders.stream()
                .mapToLong(SalesAnalytics::cpuHeavyCalculation)
                .sum();

        long sequentialTime = System.nanoTime() - sequentialStart;

        long parallelStart = System.nanoTime();

        long parallelResult = orders.parallelStream()
                .mapToLong(SalesAnalytics::cpuHeavyCalculation)
                .sum();

        long parallelTime = System.nanoTime() - parallelStart;

        System.out.println("\n6. Sequential vs Parallel:");
        System.out.println("Sequential result: " + sequentialResult);
        System.out.println("Parallel result: " + parallelResult);

        System.out.println("Sequential time: "
                + TimeUnit.NANOSECONDS.toMillis(sequentialTime)
                + " ms");

        System.out.println("Parallel time: "
                + TimeUnit.NANOSECONDS.toMillis(parallelTime)
                + " ms");

        System.out.println("Results match: "
                + (sequentialResult == parallelResult));
    }

    // Generate exactly 1,000 sample orders
    private static List<Order> generateOrders() {

        List<Order> orders = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {

            String customer = CUSTOMERS.get(i % CUSTOMERS.size());
            String category = CATEGORIES.get(i % CATEGORIES.size());
            String product = PRODUCTS.get(i % PRODUCTS.size());
            String status = STATUSES.get(i % STATUSES.size());

            double price = 100 + (i % 50) * 100;
            int quantity = 1 + (i % 5);

            orders.add(new Order(
                    i, customer, category, product,
                    price, quantity, status
            ));
        }

        return orders;
    }

    // CPU-intensive calculation for benchmarking
    private static long cpuHeavyCalculation(Order order) {

        long result = 0;
        long value = order.getOrderId();

        for (int i = 1; i <= 10000; i++) {
            result += (value * i) % 97;
        }

        return result;
    }
}
