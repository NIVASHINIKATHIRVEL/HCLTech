
public class Order {

    private final int orderId;
    private final String customer;
    private final String category;
    private final String product;
    private final double price;
    private final int quantity;
    private final String status;

    public Order(int orderId, String customer, String category,
                 String product, double price, int quantity,
                 String status) {
        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.product = product;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

    public double getRevenue() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return "Order{id=" + orderId
                + ", customer='" + customer + '\''
                + ", category='" + category + '\''
                + ", product='" + product + '\''
                + ", revenue=" + getRevenue()
                + ", status='" + status + '\''
                + '}';
    }
}
