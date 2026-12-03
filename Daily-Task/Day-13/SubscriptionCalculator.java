import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class SubscriptionCalculator {

    private static final ZoneId IST = ZoneId.of("Asia/Kolkata");
    private static final ZoneId UTC = ZoneId.of("UTC");
    public LocalDate calculateExpiryDate(Subscription subscription) {
        return subscription.getStartDate()
                .plusMonths(subscription.getDurationMonths());
    }

    public long calculateDaysRemaining(Subscription subscription) {

        LocalDate today = LocalDate.now(IST);
        LocalDate expiryDate = calculateExpiryDate(subscription);

        return ChronoUnit.DAYS.between(today, expiryDate);
    }
    public LocalDate calculateGracePeriodEnd(Subscription subscription) {

        return calculateExpiryDate(subscription)
                .plusDays(subscription.getGracePeriodDays());
    }
    public boolean isSubscriptionActive(Subscription subscription) {

        LocalDate today = LocalDate.now(IST);
        LocalDate expiryDate = calculateExpiryDate(subscription);

        return !today.isAfter(expiryDate);
    }
    public boolean isInGracePeriod(Subscription subscription) {

        LocalDate today = LocalDate.now(IST);
        LocalDate expiryDate = calculateExpiryDate(subscription);
        LocalDate graceEnd = calculateGracePeriodEnd(subscription);

        return today.isAfter(expiryDate)
                && !today.isAfter(graceEnd);
    }

    public ZonedDateTime convertIstToUtc(ZonedDateTime istDateTime) {

        return istDateTime.withZoneSameInstant(UTC);
    }

    public ZonedDateTime convertUtcToIst(ZonedDateTime utcDateTime) {

        return utcDateTime.withZoneSameInstant(IST);
    }

    public static void main(String[] args) {

        Subscription subscription = new Subscription(
                101,
                "Arun",
                LocalDate.of(2026, 1, 1),
                12,
                7
        );
        SubscriptionCalculator calculator =
                new SubscriptionCalculator();
        System.out.println("Customer: "
                + subscription.getCustomerName());
        System.out.println("Start Date: "
                + subscription.getStartDate());
        System.out.println("Expiry Date: "
                + calculator.calculateExpiryDate(subscription));
        System.out.println("Days Remaining: "
                + calculator.calculateDaysRemaining(subscription));
        System.out.println("Grace Period Ends: "
                + calculator.calculateGracePeriodEnd(subscription));
        System.out.println("Subscription Active: "
                + calculator.isSubscriptionActive(subscription));
        System.out.println("In Grace Period: "
                + calculator.isInGracePeriod(subscription));
        ZonedDateTime istTime = ZonedDateTime.of(
                2026, 12, 3, 10, 30, 0, 0, IST
        );
        ZonedDateTime utcTime = calculator.convertIstToUtc(istTime);
        System.out.println("\nIST Time: " + istTime);
        System.out.println("UTC Time: " + utcTime);
        System.out.println("Converted Back to IST: "
                + calculator.convertUtcToIst(utcTime));
    }
}
