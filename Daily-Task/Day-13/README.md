# Day-13: Subscription Calculator and Optional

## Objective

Implement a subscription calculator using Java Date and Time API and refactor a null-heavy lookup service using Optional.

## Part 1: Date and Time API

Implemented:

1. Subscription expiry date using `LocalDate.plusMonths()`.
2. Remaining days using `ChronoUnit.DAYS.between()`.
3. Grace period end date using `LocalDate.plusDays()`.
4. Subscription active-status checking.
5. Grace-period checking.
6. IST and UTC conversion using `ZonedDateTime`.

## Part 2: Optional

Implemented:

1. Subscription lookup using `Optional<Subscription>`.
2. Used `Optional.ofNullable()` for map lookup.
3. Used `orElseThrow()` to throw a custom exception.
4. Created `SubscriptionNotFoundException`.
5. Avoided returning null from service methods.

## Important concepts

| Concept | Purpose |
|---|---|
| LocalDate | Stores dates without time |
| ZonedDateTime | Stores date, time, and timezone |
| ZoneId | Identifies a timezone |
| ChronoUnit.DAYS | Calculates the difference between dates |
| plusMonths() | Calculates expiry date |
| plusDays() | Calculates grace period |
| Optional | Represents a possibly absent value |
| ofNullable() | Converts a possibly null value into Optional |
| orElseThrow() | Returns a value or throws an exception |

## IST and UTC

- IST timezone: Asia/Kolkata
- UTC timezone: UTC
- IST is 5 hours and 30 minutes ahead of UTC.
- `withZoneSameInstant()` converts a date-time while preserving the actual instant.

## Conclusion

Implemented subscription expiry calculations, remaining days, grace periods, and timezone conversions using java.time. Refactored the lookup service to use Optional and a custom exception instead of returning null.