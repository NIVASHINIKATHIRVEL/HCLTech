public class Supplier {

    private final String name;
    private final double price;
    private final int delayMillis;

    public Supplier(String name, double price, int delayMillis) {
        this.name = name;
        this.price = price;
        this.delayMillis = delayMillis;
    }

    public String getName() {
        return name;
    }

    public double fetchPrice(boolean shouldFail) throws InterruptedException {

        System.out.println(name + " started fetching price...");

        Thread.sleep(delayMillis);

        if (shouldFail) {
            throw new RuntimeException(name + " is currently unavailable");
        }

        System.out.println(name + " returned price: Rs. " + price);

        return price;
    }
}
