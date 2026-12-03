import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
public class SubscriptionService {

    private final Map<Integer, Subscription> subscriptions =
            new HashMap<>();

    // Add subscription
    public void addSubscription(Subscription subscription) {

        if (subscription == null) {
            throw new IllegalArgumentException(
                    "Subscription cannot be null");
        }

        subscriptions.put(
                subscription.getSubscriptionId(), subscription);
    }

    // Find subscription using Optional
    public Optional<Subscription> findSubscription(int subscriptionId) {

        return Optional.ofNullable(subscriptions.get(subscriptionId));
    }

    // Find subscription or throw a custom exception
    public Subscription getSubscriptionOrThrow(int subscriptionId) {

        return findSubscription(subscriptionId)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(subscriptionId));
    }

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        Subscription subscription = new Subscription(
                101,
                "Arun",
                LocalDate.of(2026, 1, 1),
                12,
                7
        );

        service.addSubscription(subscription);

        // Example 1: Existing subscription
        Optional<Subscription> result =
                service.findSubscription(101);

        result.ifPresent(student ->
                System.out.println("Found: "
                        + student.getCustomerName()));

        // Example 2: Missing subscription
        try {
            Subscription missing =
                    service.getSubscriptionOrThrow(999);

            System.out.println(missing.getCustomerName());

        } catch (SubscriptionNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
