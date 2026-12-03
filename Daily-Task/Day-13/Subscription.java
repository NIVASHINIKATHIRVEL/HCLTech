
import java.time.LocalDate;
import java.util.Objects;

public class Subscription {

    private final int subscriptionId;
    private final String customerName;
    private final LocalDate startDate;
    private final int durationMonths;
    private final int gracePeriodDays;

    public Subscription(int subscriptionId, String customerName,
                        LocalDate startDate, int durationMonths,
                        int gracePeriodDays) {

        if (subscriptionId <= 0) {
            throw new IllegalArgumentException("Invalid subscription ID");
        }

        if (durationMonths <= 0 || gracePeriodDays < 0) {
            throw new IllegalArgumentException("Invalid subscription duration");
        }

        this.subscriptionId = subscriptionId;
        this.customerName = Objects.requireNonNull(customerName,
                "Customer name cannot be null");
        this.startDate = Objects.requireNonNull(startDate,
                "Start date cannot be null");
        this.durationMonths = durationMonths;
        this.gracePeriodDays = gracePeriodDays;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getGracePeriodDays() {
        return gracePeriodDays;
    }
}
