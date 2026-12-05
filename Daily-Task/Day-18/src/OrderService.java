
public class OrderService {

    public void processOrders() {

        int[] orderIds = {101, 102, 103, 104, 105};

        for (int orderId : orderIds) {

            System.out.println("Processing order: " + orderId);

            System.out.println("Order processed");
        }
    }

    public static void main(String[] args) {

        OrderService service = new OrderService();

        service.processOrders();
    }
}
