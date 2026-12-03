
public class SubscriptionNotFoundException extends RuntimeException {

    public SubscriptionNotFoundException(int subscriptionId) {
        super("Subscription not found with ID: " + subscriptionId);
    }
}
