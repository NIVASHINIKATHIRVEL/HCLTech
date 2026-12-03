import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class PriceAggregator {

    public static void main(String[] args) throws Exception {

        List<Supplier> suppliers = Arrays.asList(
                new Supplier("Supplier A", 1200.00, 1500),
                new Supplier("Supplier B", 1150.00, 1000),
                new Supplier("Supplier C", 1100.00, 2000)
        );

        // 1. Sequential execution
        System.out.println("===== SEQUENTIAL EXECUTION =====");

        long sequentialStart = System.nanoTime();

        for (Supplier supplier : suppliers) {
            try {
                double price = supplier.fetchPrice(false);
                System.out.println(supplier.getName()
                        + " price: Rs. " + price);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Sequential fetch interrupted",
                        exception);
            }
        }

        long sequentialTime = System.nanoTime() - sequentialStart;

        // 2. ExecutorService + Callable
        System.out.println("\n===== EXECUTORSERVICE + CALLABLE =====");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        long executorStart = System.nanoTime();

        try {
            List<Callable<Double>> tasks = Arrays.asList(
                    () -> suppliers.get(0).fetchPrice(false),
                    () -> suppliers.get(1).fetchPrice(false),
                    () -> suppliers.get(2).fetchPrice(false)
            );

            List<Future<Double>> results = executor.invokeAll(tasks);

            for (int i = 0; i < results.size(); i++) {
                System.out.println(suppliers.get(i).getName()
                        + " price: Rs. " + results.get(i).get());
            }

        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }

        long executorTime = System.nanoTime() - executorStart;

        // 3. CompletableFuture + allOf
        System.out.println("\n===== COMPLETABLEFUTURE =====");

        long futureStart = System.nanoTime();

        CompletableFuture<Double> futureA =
                CompletableFuture.supplyAsync(() -> fetchSafely(
                        suppliers.get(0), false));

        CompletableFuture<Double> futureB =
                CompletableFuture.supplyAsync(() -> fetchSafely(
                        suppliers.get(1), false));

        // Supplier C deliberately fails
        CompletableFuture<Double> futureC =
                CompletableFuture.supplyAsync(() -> fetchSafely(
                        suppliers.get(2), true))
                        .exceptionally(exception -> {
                            System.out.println(
                                    "Supplier C failed: "
                                    + exception.getMessage());
                            System.out.println(
                                    "Using fallback price: Rs. 0.0");
                            return 0.0;
                        });

        CompletableFuture<Void> allResults =
                CompletableFuture.allOf(futureA, futureB, futureC);

        allResults.join();

        System.out.println("Supplier A price: Rs. " + futureA.join());
        System.out.println("Supplier B price: Rs. " + futureB.join());
        System.out.println("Supplier C price: Rs. " + futureC.join());

        long futureTime = System.nanoTime() - futureStart;

        // 4. Compare timings
        System.out.println("\n===== EXECUTION TIME COMPARISON =====");

        printTime("Sequential", sequentialTime);
        printTime("ExecutorService", executorTime);
        printTime("CompletableFuture", futureTime);

        System.out.println("\nAll supplier operations completed.");
    }

    private static double fetchSafely(
            Supplier supplier, boolean shouldFail) {

        try {
            return supplier.fetchPrice(shouldFail);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Price fetching interrupted",
                    exception);
        }
    }

    private static void printTime(String method, long time) {
        System.out.printf("%s: %.2f seconds%n",
                method, time / 1_000_000_000.0);
    }
}
